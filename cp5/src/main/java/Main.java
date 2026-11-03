import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        // Имя файла и полное имя класса задаём прямо здесь
        String fileName = "test.meeting";
        String className = "Meeting";

        try {
            // 1) Загружаем объект из файла data/<имя_файла>
            String content = ReflectionDeserializer.readFromFile(fileName);
            Object object = ReflectionDeserializer.deserialize(content, className);
            System.out.println("Загружено: " + object);

            // 2) Изменяем объект через setter
            object.getClass()
                    .getDeclaredMethod("setUsersLimit", int.class)
                    .invoke(object, 80);
            System.out.println("Изменено: " + object);

            // 3) Сохраняем объект в файл data/new_<имя_файла>
            String serialized = ReflectionSerializer.serialize(object);
            ReflectionSerializer.printFile("new_" + fileName, serialized);
            System.out.println("Сохранено в data/new_" + fileName);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}