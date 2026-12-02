<div align="center">

![torch-flashlight](docs/banner.png)

A small Android flashlight app with a resizable home-screen widget.

تطبيق أندرويد صغير لتشغيل كشاف الهاتف (الفلاش)، مع ويدجت للشاشة الرئيسية.

![release](https://img.shields.io/github/v/release/Abdelrahman1144/torch-flashlight?color=2563eb&label=release) ![downloads](https://img.shields.io/github/downloads/Abdelrahman1144/torch-flashlight/total?color=16a34a&label=downloads) ![platform](https://img.shields.io/badge/platform-Android-3ddc84?logo=android&logoColor=white) ![stars](https://img.shields.io/github/stars/Abdelrahman1144/torch-flashlight?style=flat&color=eab308) ![min Android](https://img.shields.io/badge/min%20Android-6.0%2B%20%28v1.6%29-0d9488) ![external libraries](https://img.shields.io/badge/external%20libraries-none-7c3aed) ![language](https://img.shields.io/badge/language-AR-e11d48)

[✨ Features](#-features--المزايا) · [📊 Overview](#-overview--نظرة-عامة) · [📥 Install](#-install--التثبيت) · [🧩 Source](#-source--المصدر)

</div>

## ✨ Features / المزايا

| | English | العربية |
|---|---|---|
| 🔦 | Large round button turns the flashlight on and off | زر دائري كبير يشغل ويطفئ الكشاف |
| 🧩 | Home-screen widget you can make bigger or smaller | ويدجت للشاشة الرئيسية يمكن تكبيره وتصغيره |
| 🔷 | 6 button and widget shapes: circle, rounded square, square, hexagon, flower, rounded diamond | 6 أشكال للزر والويدجت: دائرة، مربع مدور، مربع، سداسي، زهرة، معين مدوّر |
| 🎨 | 6 app icon shapes | 6 أشكال لأيقونة التطبيق |
| 🔋 | The app no longer keeps the screen on while open (since v1.6) | التطبيق لم يعد يُبقي الشاشة مضاءة أثناء فتحه (من الإصدار 1.6) |
| 📴 | No internet and no external libraries | بدون إنترنت وبدون أي مكتبات خارجية |

## 📊 Overview / نظرة عامة

![overview](docs/overview.png)

## 📥 Install / التثبيت

1. Open the [latest release](https://github.com/Abdelrahman1144/torch-flashlight/releases/latest) (v1.6) and download `Torch-v1.6.apk`. / افتح [آخر إصدار](https://github.com/Abdelrahman1144/torch-flashlight/releases/latest) (1.6) ونزّل `Torch-v1.6.apk`.
2. Open the file on your phone. Allow "Install from unknown sources" if Android asks. / افتح الملف على الهاتف. فعّل "التثبيت من مصادر غير معروفة" إن طلب الهاتف.
3. ⚠️ v1.6 is signed with a different key than v1.5 and v1.4, so delete any older version from the phone first. Only the chosen shape and icon are stored. / ⚠️ الإصدار 1.6 موقّع بمفتاح مختلف عن 1.5 و1.4، لذلك احذف أي نسخة قديمة أولاً. المحفوظ فقط هو الشكل والأيقونة.

## 🧩 Source / المصدر

- Package `com.torch.app`. Version 1.6 works from Android 6 (API 23). / الحزمة `com.torch.app`. الإصدار 1.6 يعمل من أندرويد 6 (API 23).
- `gen.py` generates the icons and the manifest. Code is in `java/`, resources in `res/`. / ملف `gen.py` يولّد الأيقونات والـ manifest. الأكواد في `java` والموارد في `res`.
- Release checksums (v1.6, `Torch-v1.6.apk`) / بصمات الإصدار:
  - SHA-256: `b85d9b568de0d63e5f9ca3cec1c706f3fef6a1e66d2da354793e715837927e02`
  - Signing certificate SHA-256 / بصمة شهادة التوقيع: `63:9B:CC:0F:EA:1E:CF:6C:03:85:54:5C:C6:C4:FE:56:B8:93:9A:99:BB:24:D4:15:F8:57:5A:4A:A8:59:8D:0C`
  - Check with `sha256sum Torch-v1.6.apk` and `apksigner verify --print-certs Torch-v1.6.apk`. / للتحقق: الأمرين أعلاه.
- Changes are listed in [CHANGELOG.md](CHANGELOG.md). License: [MIT](LICENSE). / التغييرات في CHANGELOG.md والترخيص MIT.
- The signing key is not published. Anyone who builds the app signs it with their own key, so it will not update over the official build. / مفتاح التوقيع غير منشور. من يبني التطبيق بنفسه يوقّعه بمفتاحه، ولن يتحدّث فوق النسخة الرسمية.

👨‍💻 Developer / المطوّر: عبدالرحمن
