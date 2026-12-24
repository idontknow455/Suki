#!/bin/sh
set -eux
cd "$(dirname "$0")"
git clone -q --depth 1 --branch v0.0.22 https://github.com/anomalyco/blood /tmp/blood
U=/tmp/blood/pkg/ui
mkdir -p android mac out/lib/arm64-v8a
cp -r $U/android/AndroidApp.h $U/android/host android/
cp $U/ui_host_abi.h $U/ui_host_abi_gen.h $U/ui_clips.h $U/ui_icons.h .
cp $U/mac/ui_types.h mac/
blood pkg lock
blood build suki.main --emit cdylib --target android-arm64 -o out/lib/arm64-v8a/libapp.so
BT=$ANDROID_HOME/build-tools/35.0.0
$BT/aapt2 link -o out/base.apk --manifest AndroidManifest.xml -I $ANDROID_HOME/platforms/android-35/android.jar --min-sdk-version 28 --target-sdk-version 35
(cd out && zip -q base.apk lib/arm64-v8a/libapp.so)
$BT/zipalign -f 4 out/base.apk out/suki.apk
keytool -genkeypair -keystore out/debug.jks -storepass android -keypass android -alias d -keyalg RSA -validity 10000 -dname CN=debug
$BT/apksigner sign --ks out/debug.jks --ks-pass pass:android out/suki.apk
