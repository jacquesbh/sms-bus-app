.PHONY: test unit assemble clean

unit:
	./gradlew test

test: unit

assemble:
	./gradlew assembleDebug

clean:
	./gradlew clean
