import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ReflectionDeserializer {

    public static Object deserialize(String serializedData, String className) throws Exception {
        Class<?> clazz = Class.forName(className);
        Object object = clazz.getConstructor().newInstance();

        String[] lines = serializedData.split("\n");
        for (String line : lines) {
            if (line.trim().isEmpty()) continue;

            String[] parts = line.split("=", 2);
            if (parts.length < 2) continue;

            String name = parts[0].replace("'", "").trim();
            String value = parts[1].replace("'", "").trim();

            Field field = clazz.getDeclaredField(name);
            Class<?> typeField = field.getType();
            Object objectValue = getValue(value, typeField);

            field.setAccessible(true);
            field.set(object, objectValue);
        }
        return object;
    }

    private static Object getValue(String value, Class<?> typeField) {
        if ("null".equals(value)) return null;

        if (typeField == Integer.class || typeField == int.class) {
            return Integer.valueOf(value);
        } else if (typeField == Long.class || typeField == long.class) {
            return Long.valueOf(value);
        } else if (typeField == Double.class || typeField == double.class) {
            return Double.valueOf(value);
        } else if (typeField == Boolean.class || typeField == boolean.class) {
            return Boolean.valueOf(value);
        } else if (typeField == LocalDate.class) {
            return LocalDate.parse(value, DateTimeFormatter.ofPattern("dd.MM.yyyy"));
        } else if (typeField == LocalDateTime.class) {
            return LocalDateTime.parse(value, DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss"));
        } else if (typeField == LocalTime.class) {
            return LocalTime.parse(value, DateTimeFormatter.ofPattern("HH:mm:ss"));
        } else {
            return value;
        }
    }

    public static String readFromFile(String name) throws IOException {
        // Читаем из директории data/
        Path path = Path.of("data", name);
        return Files.readString(path, StandardCharsets.UTF_8);
    }
}