# تقرير فصل كود التطبيق عن مكتبات الطرف الثالث — com.bufallobill.pikatburungributmerdu

- **إجمالي الكلاسات المحللة عبر JADX/DEX**: 32252
- **ملفات Java النظيفة داخل `gradle-scaffold/app/src/main/java/`**: 2221
- **كلاسات R8 المعزولة في `r8-obfuscated-bundles/`**: 3070
- **المكتبات المكتشفة في `build.gradle.kts`**: appcompat, constraintlayout, core-ktx, coroutines, databinding, firebase-core, gson, lifecycle, lottie, material, okhttp, recyclerview, retrofit, room, viewpager2

## 1. حزم التطبيق الأساسية (First-Party)
| الحزمة | عدد الكلاسات |
| --- | ---: |
| (راجع r8-obfuscated-bundles إذا كان التطبيق مشفراً بالكامل بـ R8) | 0 |

## 2. مكتبات الطرف الثالث والتعتيم (Third-Party & R8)
| المكتبة / المزود | عدد الكلاسات |
| --- | ---: |
| Other / Partner Packages | 10938 |
| Google / Firebase / Play Services | 8929 |
| R8 / ProGuard Obfuscated Packages | 4008 |
| NetEase IM (NIM) | 3690 |
| AndroidX / Jetpack | 2042 |
| Kotlin / Coroutines | 1042 |
| Networking (OkHttp / Retrofit / Gson) | 622 |
| Media / UI Libraries | 547 |
| Sud Gaming / MiniGames | 227 |
| Ads / Push SDKs | 204 |
| Storage (MMKV / Realm / SQLCipher) | 3 |

## 3. إصدارات المكتبات من `META-INF/*.version`
- `androidx.activity:activity` -> `1.8.2`
- `androidx.activity:activity-ktx` -> `1.8.2`
- `androidx.annotation:annotation-experimental` -> `1.3.0`
- `androidx.appcompat:appcompat` -> `1.3.1`
- `androidx.appcompat:appcompat-resources` -> `1.3.1`
- `androidx.asynclayoutinflater:asynclayoutinflater` -> `1.0.0`
- `androidx.browser:browser` -> `1.0.0`
- `androidx.cardview:cardview` -> `1.0.0`
- `androidx.constraintlayout:constraintlayout` -> `2.2.1`
- `androidx.coordinatorlayout:coordinatorlayout` -> `1.1.0`
- `androidx.core:core` -> `1.9.0`
- `androidx.core:core-ktx` -> `1.9.0`
- `androidx.cursoradapter:cursoradapter` -> `1.0.0`
- `androidx.customview:customview` -> `1.1.0`
- `androidx.databinding:baseAdapters` -> `3.5.0`
- `androidx.databinding:library` -> `3.5.0`
- `androidx.databinding:viewbinding` -> `8.9.1`
- `androidx.documentfile:documentfile` -> `1.0.0`
- `androidx.drawerlayout:drawerlayout` -> `1.1.1`
- `androidx.dynamicanimation:dynamicanimation` -> `1.0.0`
- `androidx.exifinterface:exifinterface` -> `1.3.6`
- `androidx.fragment:fragment` -> `1.3.6`
- `androidx.fragment:fragment-ktx` -> `1.3.1`
- `androidx.interpolator:interpolator` -> `1.0.0`
- `androidx.legacy:legacy-support-core-ui` -> `1.0.0`
- `androidx.legacy:legacy-support-core-utils` -> `1.0.0`
- `androidx.legacy:legacy-support-v4` -> `1.0.0`
- `androidx.lifecycle:lifecycle-extensions` -> `2.2.0`
- `androidx.loader:loader` -> `1.0.0`
- `androidx.localbroadcastmanager:localbroadcastmanager` -> `1.0.0`
- `androidx.media:media` -> `1.3.1`
- `androidx.paging:paging-runtime` -> `3.0.1`
- `androidx.paging:paging-runtime-ktx` -> `3.0.1`
- `androidx.palette:palette` -> `1.0.0`
- `androidx.print:print` -> `1.0.0`
- `androidx.profileinstaller:profileinstaller` -> `1.4.0`
- `androidx.recyclerview:recyclerview` -> `1.2.1`
- `androidx.room:room-ktx` -> `2.5.1`
- `androidx.room:room-runtime` -> `2.5.1`
- `androidx.savedstate:savedstate` -> `1.2.1`
- `androidx.savedstate:savedstate-ktx` -> `1.2.1`
- `androidx.slidingpanelayout:slidingpanelayout` -> `1.0.0`
- `androidx.sqlite:sqlite` -> `2.3.1`
- `androidx.sqlite:sqlite-framework` -> `2.3.1`
- `androidx.startup:startup-runtime` -> `1.1.1`
- `androidx.swiperefreshlayout:swiperefreshlayout` -> `1.0.0`
- `androidx.tracing:tracing` -> `1.0.0`
- `androidx.transition:transition` -> `1.4.1`
- `androidx.vectordrawable:vectordrawable` -> `1.1.0`
- `androidx.vectordrawable:vectordrawable-animated` -> `1.1.0`
- `androidx.versionedparcelable:versionedparcelable` -> `1.1.1`
- `androidx.viewpager2:viewpager2` -> `1.0.0`
- `androidx.viewpager:viewpager` -> `1.0.0`
- `com.google.android.material:material` -> `1.5.0`
- `kotlinx:coroutines:android` -> `1.6.4`
- `kotlinx:coroutines:core` -> `1.6.4`
