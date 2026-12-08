package Utils;

import Utils.DataReader.PropertyReader;
import Utils.logs.LogsUtils;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;

import static org.apache.commons.io.FileUtils.copyFile;

public class FilesUtils {
    private static final String USER_DIR = PropertyReader.getProperty("user.dir")+ File.separator;
    private FilesUtils() {
        // Prevent instantiation
    }

    // Renaming
    public static void renameFile(String oldName, String newName) {
        try {
            var targetFile = new File(oldName);
            String targetDirectory = targetFile.getParentFile().getAbsolutePath();
            File newFile = new File(targetDirectory + File.separator + newName);
            if (!targetFile.getPath().equals(newFile.getPath())) {
                copyFile(targetFile, newFile);
                FileUtils.deleteQuietly(targetFile);
                LogsUtils.info("Target File Path: \"" + oldName + "\", file was renamed to \"" + newName + "\".");
            } else {
                LogsUtils.info(("Target File Path: \"" + oldName + "\", already has the desired name \"" + newName + "\"."));
            }
        } catch (IOException e) {
            LogsUtils.error(e.getMessage());
        }
    }


    public static void createDirectory(String path) {
        try {
            File file = new File(USER_DIR+ path);
            if (!file.exists())
            {
                file.mkdirs();
                LogsUtils.info("Directory created: " + path);
            }
        }
        catch (Exception e) {
            LogsUtils.error("Failed to create directory: " + path, e.getMessage());
        }
    }

    //force delete
    public static void forceDelete(File file) {
        try {
            FileUtils.forceDeleteOnExit(file);
            LogsUtils.info("File deleted: " + file.getAbsolutePath());
        } catch (IOException e) {
            LogsUtils.error("Failed to delete file: " + file.getAbsolutePath(), e.getMessage());
        }
    }

    public static void cleanDirectory(File file)
    {
        try {
           FileUtils.deleteQuietly(file);
        }
        catch (Exception e) {
            LogsUtils.error("Failed to clean directory: " + file.getAbsolutePath(), e.getMessage());
        }
    }

    //check if the file exists
    public static boolean isFileExists( String fileName) {
        String filePath = USER_DIR + "/src/test/resources/downloads/" ;
        File file = new File(filePath+ fileName);
        return file.exists();
    }

}
