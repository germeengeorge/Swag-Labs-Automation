package Utils.Reports;

import Utils.DataReader.PropertyReader;
import Utils.logs.LogsUtils;
import com.google.common.collect.ImmutableMap;

import java.io.File;

import static Utils.DataReader.PropertyReader.getProperty;
import static com.github.automatedowl.tools.AllureEnvironmentWriter.allureEnvironmentWriter;

public class AllureEnvironment {
    public static void setEnvironmentVariables() {
        allureEnvironmentWriter(
                ImmutableMap.<String, String>builder()
                        .put("OS", getProperty("os.name"))
                        .put("Java version:", getProperty("java.runtime.version"))
                        .put("Browser", getProperty("browserType"))
                        .put("Execution Type", getProperty("executionType"))
                        .put("URL", getProperty("baseUrlWeb"))
                        .build(), PropertyReader.getProperty("allure.results.directory") + File.separator
        );
        LogsUtils.info("Allure environment variables set.");
        AllureBinary.downloadAndExtract();
    }
}
