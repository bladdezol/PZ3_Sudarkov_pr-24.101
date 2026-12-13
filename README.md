# ПЗ-3 — создание репозитория в среде разработки

Это Android Studio проект с уже инициализированным локальным Git-репозиторием.

Выполнено в локальной истории:
- основная ветка `main`;
- не менее 7 последовательных коммитов в `main`;
- ветки `Session1`, `Session2`, `Session3`;
- `Session3` слита в `Session1` через merge-коммит;
- история и все ветки сохранены в `.git`.

## Отправка в GitHub
Создайте пустой репозиторий GitHub, затем из этой папки выполните:
```bash
git remote add origin https://github.com/YOUR_USERNAME/pz3-sudarkov-pr-24.101.git
git push -u origin main
git push -u origin Session1 Session2 Session3
```
Замените `YOUR_USERNAME` на свой логин. Подключение к личному аккаунту GitHub выполнить из вашей среды разработки.
## Сборка и запуск

Требования: JDK 17, Android SDK 35 и доступ к интернету при первой сборке. В проекте закреплён Gradle 8.9.

- Windows: `gradlew.bat assembleDebug`
- macOS/Linux: `./gradlew assembleDebug`

При первом запуске скрипт скачает Gradle 8.9 в каталог пользователя, затем Gradle загрузит необходимые Android-плагины и библиотеки. APK после успешной сборки появится в `app/build/outputs/apk/debug/app-debug.apk`.

Примечание: `gradlew` и `gradlew.bat` в этом комплекте — лёгкие загрузчики Gradle, которые запускают саму дистрибуцию напрямую; стандартный `gradle-wrapper.jar` не используется.
