# Gnirehtet Connect

This fork adds an Android launcher with Connect and Disconnect buttons. It reuses the
upstream VPN consent flow and runs alongside the original app under a separate package ID.

## Connect over USB

1. Start the upstream v2.5.1 relay on the computer with `gnirehtet relay`.
2. Connect the phone with USB debugging enabled and run
   `adb reverse localabstract:gnirehtet tcp:31416`.
3. Open Gnirehtet Connect on the phone, tap **Connect**, and accept Android's VPN prompt.

Build the client with Android SDK 37 and Gradle 9.6.0 using
`./gradlew :app:assembleDebug`. The APK is generated under `app/build/outputs/apk/debug/`.
