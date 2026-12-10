

package Utils.DataReader;

import Utils.logs.LogsUtils;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.util.Collection;
import java.util.Properties;

public class PropertyReader {

    private static final Properties properties = loadProperties();

    public static Properties loadProperties() {
        Properties properties = new Properties();

        try {
            Collection<File> propertiesFiles =
                    FileUtils.listFiles(
                            new File("src/main/resources"),
                            new String[]{"properties"},
                            true
                    );

            for (File file : propertiesFiles) {
                try (var input = FileUtils.openInputStream(file)) {
                    properties.load(input);
                } catch (Exception e) {
                    LogsUtils.error(
                            "Error loading properties file: ",
                            e.getMessage()
                    );
                }
            }

            // Make JVM System Properties available as fallback
            properties.putAll(System.getProperties());

            return properties;

        } catch (Exception e) {
            LogsUtils.error(
                    "Error loading properties files: ",
                    e.getMessage()
            );
            throw new IllegalStateException(
                    "Unable to load properties files", e
            );
        }
    }

    public static String getProperty(String key) {
        String value = properties.getProperty(key);

        if (value == null) {
            throw new IllegalArgumentException("Property not found: " + key);
        }
        return value
                .replace("${user.dir}", System.getProperty("user.dir"))
                .replace("${user.home}", System.getProperty("user.home"));
    }}
