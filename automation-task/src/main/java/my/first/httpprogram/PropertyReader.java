package my.first.httpprogram;

import java.io.InputStream;
import java.util.Properties;

public class PropertyReader {

    private static final Properties properties = load();

    private static Properties load() {
        try (InputStream input =
                     PropertyReader.class
                             .getClassLoader()
                             .getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new RuntimeException("config.properties not found");
            }

            Properties props = new Properties();
            props.load(input);
            return props;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}
