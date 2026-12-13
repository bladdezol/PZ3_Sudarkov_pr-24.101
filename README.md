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
