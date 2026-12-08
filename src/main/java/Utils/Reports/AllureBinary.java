package Utils.Reports;

import Utils.DataReader.PropertyReader;
import Utils.OSUtils;
import Utils.TerminalUtils;
import Utils.logs.LogsUtils;
import org.jsoup.Jsoup;

import java.io.BufferedInputStream;
import java.io.OutputStream;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class AllureBinary {
    private static class LazyHolder
    {
    static final String VERSION = resolveVersion(); //2.34.1

    private static String resolveVersion() {
        try {
            String url = Jsoup.connect("https://github.com/allure-framework/allure2/releases/latest")
                    .followRedirects(true).execute().url().toString();
            return url.split("/tag/")[1];
        }
        catch (Exception e) {
            throw new IllegalStateException("Unable to resolve Allure version", e);
        }

    }
}

public static void downloadAndExtract() {
    try {
        String version = LazyHolder.VERSION;
        Path extractionDir = Paths.get(PropertyReader.getProperty("allure.extraction.dir"), "allure-" + version);
        if (Files.exists(extractionDir)) {
            LogsUtils.info("Allure binaries already exist.");
            return;
        }

        // Give execute permissions to the binary if not on Windows
        if (!OSUtils.getCurrentOS().equals(OSUtils.OS.WINDOWS)) {
            TerminalUtils.executeTerminalCommand("chmod", "u+x", PropertyReader.getProperty("user.dir"));
        }


        Path zipPath = downloadZip(version);
        extractZip(zipPath);

        LogsUtils.info("Allure binaries downloaded and extracted.");
        // Give execute permissions to the binary if not on Windows
        if (!OSUtils.getCurrentOS().equals(OSUtils.OS.WINDOWS)) {
            TerminalUtils.executeTerminalCommand("chmod", "u+x", getExecutable().toString());
        }
        // Clean up the zip file after extraction
        Files.deleteIfExists(Files.list(Paths.get(PropertyReader.getProperty("allure.extraction.dir"))).filter(p -> p.toString().endsWith(".zip")).findFirst().orElseThrow());

    } catch (Exception e) {
        LogsUtils.error("Error downloading or extracting binaries", e.getMessage());
    }
}
public static Path getExecutable() {
    String version = LazyHolder.VERSION;
    //C:\Users\hussi\.m2\repository\allure\allure-2.34.1\bin
    Path binaryPath = Paths.get(PropertyReader.getProperty("allure.extraction.dir"), "allure-" + version, "bin", "allure");
    return OSUtils.getCurrentOS() == OSUtils.OS.WINDOWS
            ? binaryPath.resolveSibling(binaryPath.getFileName() + ".bat")
            : binaryPath;
}

// download ZIP file for Allure
private static Path downloadZip(String version)   {
    try {
        String url = PropertyReader.getProperty("allure.zip.base.url") + version + "/allure-commandline-" + version + ".zip";
        Path zipFile = Paths.get(PropertyReader.getProperty("allure.extraction.dir"), "allure-" + version + ".zip");
        if (!Files.exists(zipFile)) {
            Files.createDirectories(Path.of(PropertyReader.getProperty("allure.extraction.dir")));
            try (BufferedInputStream in = new BufferedInputStream(new URI(url).toURL().openStream());
                 OutputStream out = Files.newOutputStream(zipFile)) {
                in.transferTo(out);
            } catch (Exception e) {
                LogsUtils.error("Invalid URL for Allure download: ", e.getMessage());
            }
        }
        return zipFile;
    } catch (Exception e) {
        LogsUtils.error("Error downloading Allure zip file", e.getMessage());
        return Paths.get("");
    }


}

//Extract ZIP file for Allure
private static void extractZip(Path zipPath)   {
    try (ZipInputStream zipInputStream = new ZipInputStream(Files.newInputStream(zipPath))) {
        ZipEntry entry;
        while ((entry = zipInputStream.getNextEntry()) != null) {
            Path filePath = Paths.get(PropertyReader.getProperty("allure.extraction.dir"), entry.getName());
            if (entry.isDirectory()) {
                Files.createDirectories(filePath);
            } else {
                Files.createDirectories(filePath.getParent());
                Files.copy(zipInputStream, filePath);
            }
        }
    } catch (Exception e) {
        LogsUtils.error("Error extracting Allure zip file", e.getMessage());
    }
}
}
