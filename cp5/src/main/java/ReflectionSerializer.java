import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ReflectionSerializer {
    public static String serialize(Object object) throws IllegalAccessException {
        Class<?> clazz = object.getClass();
        Field[] fields = clazz.getDeclaredFields();
        StringBuilder stringBuilder = new StringBuilder();

        for (Field field : fields) {
            field.setAccessible(true);
            Object value = field.get(object);

            stringBuilder.append("'").append(field.getName()).append("'='");

            if (value == null) {
                stringBuilder.append("null");
            } else {
                switch (value.getClass().getCanonicalName()) {
                    case "java.time.LocalTime": {
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
                        stringBuilder.append(((LocalTime) value).format(formatter));
                        break;
                    }
                    case "java.time.LocalDate": {
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
                        stringBuilder.append(((LocalDate) value).format(formatter));
                        break;
                    }
                    case "java.time.LocalDateTime": {
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
                        stringBuilder.append(((LocalDateTime) value).format(formatter));
                        break;
                    }
                    default: {
                        stringBuilder.append(value.toString());
                    }
                }
            }
            stringBuilder.append("'\n");
        }
        return stringBuilder.toString();
    }

    public static void printFile(String fileName, String text) throws IOException {
        // Сохраняем в директорию data/
        Path path = Path.of("data", fileName);
        Files.createDirectories(path.getParent());
        Files.writeString(path, text, StandardCharsets.UTF_8);
    }
}