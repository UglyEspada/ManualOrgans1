# Manual Organs — Forge 1.12.2

Рабочий каркас мода для Minecraft Java Edition 1.12.2 и Forge 14.23.5.2860.

## Сборка

Требуется Java 8. Выполните `./gradlew setupDecompWorkspace`, затем `./gradlew build`. JAR появится в `build/libs/`.

## Запуск разработки

`./gradlew setupDecompWorkspace idea` или `./gradlew setupDecompWorkspace eclipse`, затем запустите конфигурацию Forge client.

## Игровой цикл

После 10 минут игрового времени сервер активирует новый орган без повторений. Орган сохраняется в capability игрока, стабильность снижается на серверном тике, а ПКМ с органом открывает интерфейс управления. Хронограф и сканер открывают терминальный интерфейс. Настройки и состояние сохраняются через capability NBT.

Команды доступны операторам через `/organs start`, `stop`, `reset`, `status`, `time <секунды>`, `give <organ|all>`, `difficulty <easy|normal|hard|nightmare>`, `heal`.

## Один JAR

После установки JDK 8 и Gradle 4.x выполните `./build_one_jar.sh`. Готовый мод будет в `build/libs/manualorgans-1.0.0.jar`.
