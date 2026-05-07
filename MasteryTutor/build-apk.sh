#!/usr/bin/env bash
# build-apk.sh — builds a sideloadable debug APK for Mastery Tutor
# Usage: ./build-apk.sh [device-id]   (device-id optional, for direct install)
set -e

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$SCRIPT_DIR"

# ── 1. Locate Android SDK ────────────────────────────────────────────────────
if [ -f local.properties ]; then
    SDK=$(grep '^sdk.dir=' local.properties | cut -d= -f2- | tr -d '\r')
fi
if [ -z "$SDK" ] && [ -n "$ANDROID_HOME" ]; then SDK="$ANDROID_HOME"; fi
if [ -z "$SDK" ] && [ -n "$ANDROID_SDK_ROOT" ]; then SDK="$ANDROID_SDK_ROOT"; fi
if [ -z "$SDK" ]; then
    # Common default paths
    for path in \
        "$HOME/Library/Android/sdk" \
        "$HOME/Android/Sdk" \
        "/opt/android-sdk" \
        "/usr/local/android-sdk"
    do
        [ -d "$path" ] && { SDK="$path"; break; }
    done
fi
if [ -z "$SDK" ]; then
    echo "❌  Cannot find Android SDK."
    echo "    Set ANDROID_HOME or add sdk.dir= to local.properties"
    exit 1
fi

echo "✅  Using SDK: $SDK"

# ── 2. Write local.properties if missing ─────────────────────────────────────
if [ ! -f local.properties ]; then
    echo "sdk.dir=$SDK" > local.properties
    echo "✅  Created local.properties"
fi

# ── 3. Build debug APK ───────────────────────────────────────────────────────
echo ""
echo "⚙️   Building debug APK…"
./gradlew assembleDebug --no-daemon

APK="$SCRIPT_DIR/app/build/outputs/apk/debug/app-debug.apk"
if [ ! -f "$APK" ]; then
    echo "❌  Build failed — APK not found at expected path."
    exit 1
fi

APK_SIZE=$(du -sh "$APK" | cut -f1)
echo ""
echo "✅  Build successful!"
echo "    APK:  $APK"
echo "    Size: $APK_SIZE"
echo ""

# ── 4. Optional: install via ADB ─────────────────────────────────────────────
DEVICE="${1:-}"
ADB="$SDK/platform-tools/adb"

if [ -n "$DEVICE" ]; then
    echo "📲  Installing to device: $DEVICE"
    "$ADB" -s "$DEVICE" install -r "$APK"
    echo "✅  Installed!"
elif command -v "$ADB" &>/dev/null || [ -f "$ADB" ]; then
    DEVICES=$("$ADB" devices | grep -v "List" | grep "device$" | awk '{print $1}')
    COUNT=$(echo "$DEVICES" | grep -c . 2>/dev/null || echo 0)
    if [ "$COUNT" -eq 1 ]; then
        echo "📲  One device found — installing automatically…"
        "$ADB" install -r "$APK"
        echo "✅  Installed! Launch 'Mastery Tutor' on your phone."
    elif [ "$COUNT" -gt 1 ]; then
        echo "📱  Multiple devices found. Run:"
        echo "    adb devices"
        echo "    ./build-apk.sh <device-id>"
    else
        echo "💡  No device connected via USB."
        echo "    Transfer $APK to your phone and open it to install."
    fi
else
    echo "💡  ADB not found. Transfer the APK to your phone manually:"
    echo "    $APK"
fi
