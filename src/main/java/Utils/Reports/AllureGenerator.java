package Utils.Reports;

import Utils.DataReader.PropertyReader;
import Utils.FilesUtils;
import Utils.OSUtils;
import Utils.TerminalUtils;
import Utils.TimeUtils;
import Utils.logs.LogsUtils;
import org.apache.commons.io.FileUtils;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class AllureGenerator {
    public static void generateReports(boolean isSingleFile) {
        Path outputFolder = Path.of(isSingleFile ? PropertyReader.getProperty("allure.report.path") : PropertyReader.getProperty("allure.full.report.path"));
        List<String> command = new ArrayList<>(List.of(
                AllureBinary.getExecutable().toString(),
                "generate",
                PropertyReader.getProperty("allure.results.directory"),
                "-o", outputFolder.toString(),
                "--clean"
        ));
        if (isSingleFile) command.add("--single-file");
        TerminalUtils.executeTerminalCommand(command.toArray(new String[0]));
    }

    public static String renameReport() {
        String newFileName = PropertyReader.getProperty("allure.report.prefix") + TimeUtils.getFullTimeStamp() + PropertyReader.getProperty("allure.report.extension");
        FilesUtils.renameFile(
                Paths.get(
                        PropertyReader.getProperty("allure.report.path"),
                        PropertyReader.getProperty("allure.report.index")
                ).toString(),
                newFileName
        );        return newFileName;
    }

    public static void openReport(String reportFileName) {
        if (!PropertyReader.getProperty("OpenAllureReportAfterExecution").equalsIgnoreCase("true")) return;

        Path reportPath = Paths.get(
                PropertyReader.getProperty("allure.report.path"),
                reportFileName
        );        switch (OSUtils.getCurrentOS()) {
            case WINDOWS -> TerminalUtils.executeTerminalCommand("cmd.exe", "/c", "start", reportPath.toString());
            case MAC, LINUX -> TerminalUtils.executeTerminalCommand("open", reportPath.toString());
            default -> LogsUtils.warn("Opening Allure Report is not supported on this OS.");
        }
    }

    public static void copyHistory() {
        try {
            FileUtils.copyDirectory(
                    Paths.get(PropertyReader.getProperty("allure.history.folder")).toFile(),
                    Paths.get(PropertyReader.getProperty("allure.results.history.folder")).toFile()
            );        } catch (Exception e) {
            LogsUtils.error("Error copying history files", e.getMessage());
        }
    }
}
