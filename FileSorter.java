import java.io.*;          // Подключаем классы для работы с файлами и каталогами
import java.nio.file.*;    // Подключаем современные классы для операций с файлами (перемещение и т.д.)

public class FileSorter {

    public static void main(String[] args) {
        // путь к каталогу, где лежат файлы
        String directoryPath = "/Users/vlad/Documents/SMOLA.LAB";

        // Метод сортировки файлов по типу
        sortFiles(directoryPath);
    }

    public static void sortFiles(String directoryPath) {

        // создаем объект File представляющий каталог
        File directory = new File(directoryPath);

        // Проверяем путь
        if (!directory.isDirectory()) {
            System.out.println("Указанный путь не является каталогом");
            return;
        }

        // получаем список всех файлов и папок внутри каталога
        File[] files = directory.listFiles();

        // Проверяем пустой католог или нет
        if (files == null || files.length == 0) {
            System.out.println("Каталог пуст");
            return;
        }

        // перебираем каждый объект в каталоге
        for (File file : files) {

            // проверяем, что это именно файл
            if (file.isFile()) {

                // получаем имя файла
                String fileName = file.getName();

                // ищем последнюю точку
                int dotIndex = fileName.lastIndexOf('.');

                // получаем расширение файла
                String extension = fileName.substring(dotIndex + 1);

                // Создаем папку с именем расширения
                File subdirectory = new File(directory, extension);

                // проверкак на существование папки с таким именем
                if (!subdirectory.exists()) {
                    subdirectory.mkdir();
                }

                try {
                    // Получаем путь к исходному файлу
                    Path start_path = file.toPath();

                    // папка расширения + имя файла
                    Path end_path = new File(subdirectory, fileName).toPath();

                    // Перемещаем файл в соответствующую папку, если уже есть такой, то заменяем
                    Files.move(
                            start_path,
                            end_path,
                            StandardCopyOption.REPLACE_EXISTING
                    );

                    System.out.println(
                            "Файл " + fileName +
                                    " перемещен в " +
                                    extension +
                                    " подкаталог"
                    );

                } catch (IOException e) {
                    // при ошибке перемещения
                    System.err.println(
                            "Ошибка при перемещении файла " +
                                    fileName
                    );
                }

            }
        }
    }
}