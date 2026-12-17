# MFCS — Mongolian Fighting Championship Status

**Kotlin** болон **Jetpack Compose** ашиглан хөгжүүлсэн Android аппликейшн (`com.example.mfcs_mongolianfightingchampionshipstatus`).

## Төслийн тухай

`MFCS (Mongolian Fighting Championship Status)` нь хичээлийн хүрээнд Android Studio дээр хөгжүүлсэн, тулааны урлагийн тэмцээний төлөв болон мэдээллийг харуулах зориулалттай апп юм.

> Тэмдэглэл: Төсөлд шинэ дэлгэц, өгөгдлийн эх үүсвэр, нэмэлт функцүүд орсны дараа энэ тайлбарыг өргөтгөн шинэчлэх боломжтой.

## Ашигласан технологиуд

* **Хэл:** Kotlin
* **UI Framework:** Jetpack Compose + Material 3 (`androidx.compose.material3`)
* **Build System:** Gradle (Kotlin DSL)
* **Java хувилбар:** Java 11
* **SDK хувилбарууд:**
    * `minSdk`: 24
    * `targetSdk`: 37
    * `compileSdk`: 37

## Төслийн бүтэц

* `app/build.gradle.kts` — Апп модулийн сангууд (dependencies), Compose тохиргоо болон SDK хувилбарууд
* `app/src/main/AndroidManifest.xml` — Аппликейшний manifest болон `MainActivity`-ийн эхлэх тохиргоо
* `app/src/main/java/com/example/mfcs_mongolianfightingchampionshipstatus/MainActivity.kt` — Гол Activity болон Compose UI-ийн эхлэх цэг

