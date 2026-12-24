# Flypy build notes

This branch contains a dictionary-light Xiaohe/Flypy input prototype for Chinese subtypes.

- Type standard Xiaohe double-pinyin codes with the Latin keyboard.
- Tap a visible Chinese candidate to commit it.
- The bundled starter codebook is intentionally small; it is not a full predictive dictionary.
- The beta build uses the isolated application ID suffix `.flypy` and the debug signing key so it can be installed beside an existing FlorisBoard beta without uninstalling it.
- Target runtime: Android 8.0+ (minSdk 26), including Android 11.

The source dependency set requires Android API 37 at compile time. The APK still targets API 30 for Android 11 compatibility.

Build locally with:

```sh
./gradlew :app:assembleBeta
```
