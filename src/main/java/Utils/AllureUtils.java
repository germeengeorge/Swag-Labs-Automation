package Utils;

import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.nio.file.Path;

import static java.nio.file.Files.newInputStream;

public class AllureUtils {
    public static void cleanAllureResults() {
        FileUtils.deleteQuietly(new File("TestOutput/allure-results"));
    }

    public static void screenshotToAllureReport(String screenshotName, String path) {
        try {
           // File Screenshot = new File(path);
            Allure.addAttachment(screenshotName, newInputStream(Path.of(path)));
        } catch (Exception e) {
            System.out.println("Error " + e.getMessage());
        }
    }
}
