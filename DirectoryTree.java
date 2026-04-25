import java.io.*;  // Подключаем классы для работы с файлами и каталогами

public class DirectoryTree {

    public static void main(String[] args) {

        String directoryPath = "/Applications";

        // уровень вложенности
        int depth = 2;

        // начинаем с глубины 0
        printDirectoryTree(directoryPath, depth, 0);
    }

    public static void printDirectoryTree(
            String directoryPath, // путь к каталогу
            int maxDepth,         // максимальная глубина
            int currentDepth      // текущая глубина
    ) {

        // создаем File для работы с каталогом
        File directory = new File(directoryPath);

        // проверяем, что указанный путь является каталогом
        if (!directory.isDirectory()) {
            System.out.println("Укажите путь к каталогу");
            return;
        }

        // прекращаем рекурсию если достигли глубины
        if (currentDepth > maxDepth) {
            return;
        }

        // получаем список только подкаталогов
        File[] subdirectories = directory.listFiles(File::isDirectory);

        // удалось ли получить список каталогов
        if (subdirectories == null) {
            return;
        }

        // перебираем каждый подкаталог
        for (File subdirectory : subdirectories) {

            // создаем отступ в зависимости от уровня вложенности
            String indent = "  ".repeat(currentDepth);

            // Выводим имя каталога с отступом
            System.out.println(indent + subdirectory.getName());

            // рекурсивно вызываем метод для следующего уровня
            printDirectoryTree(
                    subdirectory.getPath(),
                    maxDepth,
                    currentDepth + 1
            );
        }
    }
}
