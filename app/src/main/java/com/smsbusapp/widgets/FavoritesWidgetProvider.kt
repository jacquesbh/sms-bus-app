package com.smsbusapp.widgets

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.view.View
import android.widget.RemoteViews
import com.smsbusapp.MainActivity
import com.smsbusapp.R
import com.smsbusapp.SmsBusApplication
import com.smsbusapp.domain.BusLine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

class FavoritesWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        appWidgetIds.forEach { widgetId ->
            updateWidget(context, appWidgetManager, widgetId)
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action == AppWidgetManager.ACTION_APPWIDGET_UPDATE) {
            val manager = AppWidgetManager.getInstance(context)
            val ids = manager.getAppWidgetIds(ComponentName(context, FavoritesWidgetProvider::class.java))
            ids.forEach { widgetId ->
                updateWidget(context, manager, widgetId)
            }
        }
    }

    private fun updateWidget(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetId: Int
    ) {
        val app = context.applicationContext as? SmsBusApplication ?: return
        val favorites = runBlocking { app.container.favoritesRepository.favorites.first() }
        val lines = app.container.busCatalog.lines
            .filter { favorites.contains(it.number) }
            .sortedWith(compareBy { it.number.toIntOrNull() ?: Int.MAX_VALUE })
            .take(4)

        val views = RemoteViews(context.packageName, R.layout.widget_favorites)
        views.setTextViewText(R.id.widget_title, context.getString(R.string.section_favorites))

        if (lines.isEmpty()) {
            views.setViewVisibility(R.id.widget_empty, View.VISIBLE)
            views.setTextViewText(R.id.widget_empty, context.getString(R.string.widget_empty))
        } else {
            views.setViewVisibility(R.id.widget_empty, View.GONE)
        }

        val slots = listOf(
            R.id.widget_bus_1,
            R.id.widget_bus_2,
            R.id.widget_bus_3,
            R.id.widget_bus_4
        )

        slots.forEachIndexed { index, viewId ->
            val line = lines.getOrNull(index)
            if (line == null) {
                views.setViewVisibility(viewId, View.GONE)
            } else {
                views.setViewVisibility(viewId, View.VISIBLE)
                views.setTextViewText(viewId, "Bus ${line.number}")
                val color = runCatching {
                    android.graphics.Color.parseColor(line.colorHex)
                }.getOrElse { android.graphics.Color.parseColor("#4FC3F7") }
                views.setInt(viewId, "setBackgroundColor", color)
                views.setOnClickPendingIntent(viewId, createLaunchIntent(context, line))
            }
        }

        appWidgetManager.updateAppWidget(appWidgetId, views)
    }

    private fun createLaunchIntent(context: Context, line: BusLine): PendingIntent {
        val intent = Intent(context, MainActivity::class.java).apply {
            putExtra(MainActivity.EXTRA_BUS_NUMBER, line.number)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val requestCode = line.number.hashCode()
        return PendingIntent.getActivity(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    companion object {
        fun requestUpdate(context: Context) {
            val intent = Intent(context, FavoritesWidgetProvider::class.java).apply {
                action = AppWidgetManager.ACTION_APPWIDGET_UPDATE
            }
            context.sendBroadcast(intent)
        }
    }
}
