## Inches Converter

Tiny Android app that converts inches to meters. Type a number, tap Calculate, done.

### Requirements
- Android Studio (recent version)
- Android SDK 24+ (minSdk 24, target/compileSdk 36)
- Gradle wrapper is included; no manual setup needed

### Run it (Android Studio)
1. Open the project folder.
2. Let Gradle sync.
3. Select a device/emulator and hit Run.

### Build from the command line
```bash
./gradlew assembleDebug
# optional: install on a device
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

### Code map
- Activity: `app/src/main/java/com/example/inchesconverter/MainActivity.java`
- Layout: `app/src/main/res/layout/activity_main.xml`

### Troubleshooting (Windows file locks)
If you hit "Unable to delete directory .../app/build":
```bash
./gradlew --stop
taskkill /F /IM java.exe /IM javaw.exe /IM gradle* /IM kotlinc* /IM aapt2.exe 2> NUL || true
powershell -NoProfile -ExecutionPolicy Bypass -Command "Remove-Item -LiteralPath 'C:\\Users\\feihuan.peng\\source\\android\\InchesConverter\\app\\build' -Recurse -Force -ErrorAction SilentlyContinue"
./gradlew clean assembleDebug --no-daemon -Dorg.gradle.vfs.watch=false --stacktrace
```


