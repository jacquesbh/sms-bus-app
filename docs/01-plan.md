# Execution Plan (50 Steps)

1. Define project scope and non-goals.
2. Choose Android-native stack (Kotlin + Jetpack Compose).
3. Initialize Gradle project structure.
4. Configure app namespace and SDK versions.
5. Enable Compose and Material 3.
6. Add DataStore dependency for favorites and tickets.
7. Add serialization dependency for ticket storage.
8. Define core domain models (bus line, destination, ticket).
9. Create hardcoded bus catalog data source.
10. Implement favorites storage with DataStore.
11. Implement ticket storage with DataStore.
12. Build repository layer to expose flows.
13. Add SMS sender abstraction.
14. Implement SMS sender with SmsManager.
15. Define SMS content formatting rules.
16. Add broadcast receiver for SMS replies.
17. Parse and filter incoming replies by short code.
18. Persist incoming ticket messages.
19. Create ViewModel for UI state.
20. Combine bus list with favorites ordering.
21. Expose selected bus and destination state.
22. Expose quantity state for ticket purchase.
23. Add UI event handling for send action.
24. Build list UI for bus lines.
25. Add favorite toggle UI.
26. Add bus color chips.
27. Implement ticket purchase bottom sheet.
28. Add destination selector UI.
29. Add ticket quantity stepper.
30. Add send button with permission guard.
31. Add header and explanatory copy.
32. Add ticket inbox section UI.
33. Render incoming ticket messages list.
34. Add empty state for ticket inbox.
35. Add SMS permission request flow.
36. Add app theme and typography.
37. Configure Google Fonts provider.
38. Add color palette and surfaces.
39. Add UI animation for list appearance.
40. Add unit tests for SMS formatting.
41. Add unit tests for favorites repository.
42. Add unit tests for ticket storage.
43. Add unit tests for bus ordering logic.
44. Document SMS permissions behavior.
45. Document app architecture and data flow.
46. Document UI behavior and navigation.
47. Document testing strategy.
48. Document setup and build steps.
49. Document known limitations and device requirements.
50. Review all docs for completeness.
