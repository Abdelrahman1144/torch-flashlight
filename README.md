<div align="center">

<img src="preview.png" width="112" alt="Torch">

# الكشّاف · Torch

تطبيق أندرويد صغير لتشغيل كشاف الهاتف، مع ويدجت للشاشة الرئيسية تكبّره وتصغّره زي ما تحب.

*A small Android flashlight app with a resizable home-screen widget.*

![release](https://img.shields.io/github/v/release/Abdelrahman1144/torch-flashlight?style=for-the-badge&labelColor=4C1D95&color=7C3AED)
![downloads](https://img.shields.io/endpoint?url=https://raw.githubusercontent.com/Abdelrahman1144/torch-flashlight/main/docs/downloads.json&style=for-the-badge&labelColor=4C1D95&color=7C3AED)
![platform Android](https://img.shields.io/badge/platform-Android-7C3AED?style=for-the-badge&labelColor=4C1D95&color=7C3AED&logo=android&logoColor=white)
![min Android 6.0+](https://img.shields.io/badge/min%20Android-6.0%2B-6D28D9?style=for-the-badge&labelColor=4C1D95&color=6D28D9)
![no internet](https://img.shields.io/badge/no%20internet-8B5CF6?style=for-the-badge&labelColor=4C1D95&color=8B5CF6)
![license All Rights Reserved](https://img.shields.io/badge/license-All%20Rights%20Reserved-6D28D9?style=for-the-badge&labelColor=4C1D95&color=6D28D9)

[🎯 إيه هو البرنامج؟](#s1) · [✨ أهم المزايا](#s2) · [📥 التركيب من ملف APK](#s3) · [🔄 التحديث](#s4) · [🕘 سجل الإصدارات](#s5) · [📸 لقطات الشاشة](#s6) · [📥 التحميل](#s7) · [✨ المزايا الكاملة بالعربية](#s8)

</div>


> ## ⚠️ Legal notice

> **All rights reserved.** Copyright © 2026 Abdelrahman A. Saeed. This repository and everything in it is the owner's property. Copying, republishing, modifying, redistributing or using any part of it, in whole or in part, is allowed **only** with the owner's personal permission, given by the owner's own mark. Any copy, fork, build or redistribution that does not carry the owner's mark is unauthorized use and is not permitted.
>
> **كل الحقوق محفوظة.** حقوق النشر © 2026 عبدالرحمن عبدالونيس سعيد. هذا المستودع وكل ما فيه ملك لصاحبه. النسخ أو إعادة النشر أو التعديل أو إعادة التوزيع أو استخدام أي جزء منه، كله أو بعضه، مسموح **فقط** بإذن شخصي من صاحب العمل، ويُوثَّق الإذن بعلامة الملكية الخاصة به. أي نسخة أو تفريعة أو بناء أو إعادة توزيع من غير علامة الملكية = استخدام غير مصرح به وغير مسموح.
>
> The owner's permission is the ownership marker `ABDO-OWN-torch-flashlight-2026`, written in the source files listed below. A copy is authorized only if the owner has marked it with this marker. Removing, changing or forging the marker is not permitted.
>
> **إزاي الإذن بيتوثّق.** إذن صاحب العمل هو علامة الملكية `ABDO-OWN-torch-flashlight-2026`، وهي مكتوبة في ملفات السورس المذكورة تحت. النسخة تعتبر مصرح بها فقط لو صاحب العمل حاطط عليها العلامة دي. إزالة العلامة أو تغييرها أو تزويرها غير مسموح.
>
> - `java/com/torch/app/MainActivity.java`
> - `java/com/torch/app/Torch.java`
> - `java/com/torch/app/Shapes.java`
> - `java/com/torch/app/TorchWidget.java`


<a id="s1"></a>

## 🎯 إيه هو البرنامج؟

تطبيق صغير وظيفته واحدة: تشغيل كشاف الهاتف وإطفاؤه. زر دائري كبير في النص، وويدجت على الشاشة الرئيسية تشغّله من غير ما تفتح التطبيق، وتقدر تكبّر الويدجت أو تصغّره على قد ما يناسبك.

من الإصدار 1.6 التطبيق مش بيخلي الشاشة منوّرة وهو مفتوح، وبيحفظ شكل الزر والأيقونة اللي اخترتهم بس.


<a id="s2"></a>

## ✨ أهم المزايا

| | الميزة | التفاصيل |
|---|---|---|
| 🔦 | زر كبير | زر دائري كبير في وسط الشاشة يشغّل ويطفئ الكشاف |
| 🧩 | ويدجت مرن | ويدجت للشاشة الرئيسية بتكبّره وتصغّره زي ما تحب |
| 🔷 | 6 أشكال | دائرة، مربع مدوّر، مربع، سداسي، زهرة، معين مدوّر، للزر والويدجت |
| 🎨 | 6 أيقونات | 6 أشكال لأيقونة التطبيق تختار منها |
| 🔋 | من غير ما يمنع النوم | من 1.6 التطبيق مش بيخلي الشاشة منوّرة وهو مفتوح |
| 📴 | بدون إنترنت | مفيش صلاحية إنترنت ومفيش أي مكتبة خارجية |


<a id="s3"></a>

## 📥 التركيب من ملف APK / Install from the APK

1. افتح [صفحة الإصدارات](https://github.com/Abdelrahman1144/torch-flashlight/releases/latest) ونزّل `Torch-v1.6.apk`. / Open the [latest release](https://github.com/Abdelrahman1144/torch-flashlight/releases/latest) and download `Torch-v1.6.apk`.
2. افتح الملف على الهاتف. لو طلب أندرويد السماح بالتثبيت من مصدر غير معروف، فعّله. / Open the file on the phone. If Android asks, allow installing from this source.
3. ⚠️ الإصدار 1.6 موقّع بمفتاح مختلف عن 1.5 و 1.4، فاحذف أي نسخة قديمة من الهاتف الأول. / v1.6 is signed with a different key than 1.5 and 1.4, so delete any older version from the phone first.

<a id="s4"></a>

## 🔄 التحديث / Updates

التطبيق مش بيقرأ أي إعدادات من سيرفر، فالتحديث بييجي بملف APK جديد من [صفحة الإصدارات](https://github.com/Abdelrahman1144/torch-flashlight/releases). ثبّت النسخة الجديدة فوق القديمة بنفس مفتاح التوقيع وبياناتك بتضل زي ما هي. / The app does not read any settings from a server, so updates arrive as a new APK on the [Releases page](https://github.com/Abdelrahman1144/torch-flashlight/releases). Install it over the old version, same signing key, and your data stays.

<a id="s5"></a>

## 🕘 سجل الإصدارات / Version history

آخر 3 إصدارات، وكل الإصدارات في [صفحة الإصدارات](https://github.com/Abdelrahman1144/torch-flashlight/releases).

| الإصدار | التاريخ | اللي اتغير |
|---|---|---|
| [`v1.6`](https://github.com/Abdelrahman1144/torch-flashlight/releases/tag/v1.6) | 2026-12-02 | Source now matches the README: the screen no longer stays on while the app is open (the v1.5 code change was not in the repo until now). |
| [`v1.5`](https://github.com/Abdelrahman1144/torch-flashlight/releases/tag/v1.5) | 2026-12-01 | إصلاح استهلاك البطارية: كان التطبيق يُبقي الشاشة مضاءة طوال فترة فتحه بسبب علَم FLAG_KEEP_SCREEN_ON، وتمت إزالته. الآن تنطفئ الشاشة حسب إعدادات الهاتف. |
| [`v1.4`](https://github.com/Abdelrahman1144/torch-flashlight/releases/tag/v1.4) | 2026-11-30 | الإصدار: 1.4  /  حزمة com.torch.app أول إصدار موسوم من الكشاف. كشاف يعمل من التطبيق ومن الودجت. ودجت للشاشة الرئيسية يمكن تغيير حجمه. |


<a id="s6"></a>

## 📸 لقطات الشاشة / Screenshots

<div align="center">

<img src="docs/overview.png" width="210" alt="overview.png">

</div>


<a id="s7"></a>

## 📥 التحميل / Download

**[⬇️ أحدث إصدار · Latest release](https://github.com/Abdelrahman1144/torch-flashlight/releases/latest)** — ملف `Torch-v1.6.apk`.

<a id="s8"></a>

## ✨ المزايا الكاملة بالعربية

- زر دائري كبير يشغّل ويطفئ الكشاف.
- ويدجت للشاشة الرئيسية يمكن تكبيره وتصغيره.
- 6 أشكال للزر والويدجت: دائرة، مربع مدوّر، مربع، سداسي، زهرة، معين مدوّر.
- 6 أشكال لأيقونة التطبيق.
- من الإصدار 1.6 التطبيق لم يعد يُبقي الشاشة مضاءة أثناء فتحه.
- بدون إنترنت وبدون أي مكتبات خارجية.

<a id="s9"></a>

## ✨ Full features in English

- A large round button turns the flashlight on and off.
- A home-screen widget you can make bigger or smaller.
- 6 button and widget shapes: circle, rounded square, square, hexagon, flower, rounded diamond.
- 6 app icon shapes.
- Since v1.6 the app no longer keeps the screen on while it is open.
- No internet permission and no external libraries.

<a id="s10"></a>

## 🔒 التوافق والخصوصية / Compatibility and privacy

| | English | العربية |
|---|---|---|
| 📱 | Package `com.torch.app`. Android 6.0+ (API 23). | الحزمة `com.torch.app`. أندرويد 6.0 أو أحدث (API 23). |
| 💾 | Only the chosen shape and icon are stored. | المحفوظ فقط هو الشكل والأيقونة اللي اخترتهم. |
| 🔒 | No internet permission at all. | مفيش صلاحية إنترنت أصلاً. |

بصمات إصدار 1.6 (`Torch-v1.6.apk`):

- SHA-256: `b85d9b568de0d63e5f9ca3cec1c706f3fef6a1e66d2da354793e715837927e02`
- بصمة شهادة التوقيع: `63:9B:CC:0F:EA:1E:CF:6C:03:85:54:5C:C6:C4:FE:56:B8:93:9A:99:BB:24:D4:15:F8:57:5A:4A:A8:59:8D:0C`

للتحقق: `sha256sum Torch-v1.6.apk` و `apksigner verify --print-certs Torch-v1.6.apk`. / Check with those two commands.


<a id="s11"></a>

## 🧩 البناء من المصدر / Build from source

- الأكواد في `java/` والموارد في `res/`، و`gen.py` بيولّد الأيقونات و`AndroidManifest.xml`. / Code is in `java/`, resources in `res/`, and `gen.py` generates the icons and the manifest.
- التغييرات في [CHANGELOG.md](CHANGELOG.md). / Changes are listed in [CHANGELOG.md](CHANGELOG.md).

مفتاح التوقيع مش منشور. أي حد يبني التطبيق بنفسه بيوقّعه بمفتاحه، فمش هيتحدّث فوق النسخة الرسمية. / The signing key is not published, so a self-built copy will not update over the official build.


<a id="s12"></a>

## 👨‍💻 المطور / Developer

**عبدالرحمن عبدالونيس** — [@Abdelrahman1144](https://github.com/Abdelrahman1144)

تطبيقات أندرويد عربية، مجانية وبدون إعلانات. / Arabic-first Android apps. Free, no ads.

**صدقة جارية على والداي، الله يعطيهم الصحة والعافية.**

© جميع الحقوق محفوظة. / All rights reserved.
