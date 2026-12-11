Лабораторная работа 8
Откройте эту папку отдельно в Android Studio. Gradle JVM 21.
Android SDK Platform 36; минимальная версия устройства Android 24.
Путь SDK указан в local.properties. После переноса на другой компьютер исправьте этот путь.

Сборка: bash gradlew assembleDebug
Локальные тесты: bash gradlew testDebugUnitTest
Проверка кода: bash gradlew lintDebug
UI-тесты: bash gradlew connectedDebugAndroidTest (нужен эмулятор)
Альтернативный запуск UI-тестов:
bash gradlew assembleDebug assembleDebugAndroidTest
Установите app/build/outputs/apk/debug/app-debug.apk и тестовый APK через adb install -r.
Запустите adb shell am instrument -w -r ru.kemsu.mobile.lab8.marsphotos.test/androidx.test.runner.AndroidJUnitRunner

Папки: verification - реальные протоколы; screenshots - снимки эмулятора.
Локальные unit-тесты не обращаются к публичным API.

Mars Photos доработан из starter по ссылке 36 методички. Готовая ветка main не копировалась.
API: https://android-kotlin-fun-mars-server.appspot.com/photos
Retrofit + kotlinx.serialization (поле img_src), suspend, репозиторий и ручное DI через AppContainer.
ViewModel получает репозиторий в конструкторе. Состояния Loading/Success/Error, повторная загрузка.
Coil отображает адаптивную сетку, placeholder и значок ошибки отдельно для каждого изображения.
В unit-тестах FakeDataSource/FakeMarsApiService соответствуют разделу методички о тестировании DI.
Отдельный MarsTransportTest выполняет настоящий HTTP GET к локальному MockWebServer:
реальный Retrofit, сериализация и репозиторий; ответ сервера - тестовый, не NASA.
MarsErrorScreenTest проверяет экран ошибки и действие кнопки повторной попытки без внешней сети.
