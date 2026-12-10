package Utils;

import Utils.logs.LogsUtils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TerminalUtils {

    public static void executeTerminalCommand(String... commandParts) {

        try {
            Process process = Runtime.getRuntime().exec(commandParts);

            // Read standard output
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream()))) {

                String line;
                while ((line = reader.readLine()) != null) {
                    LogsUtils.info("[COMMAND OUTPUT] " + line);
                }
            }

            // Read error output
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getErrorStream()))) {

                String line;
                while ((line = reader.readLine()) != null) {
                    LogsUtils.error("[COMMAND ERROR] " + line);
                }
            }

            int exitCode = process.waitFor();

            if (exitCode != 0) {
                LogsUtils.error("Command failed with exit code: " + exitCode);
            } else {
                LogsUtils.info("Command executed successfully");
            }

        } catch (IOException | InterruptedException e) {
            LogsUtils.error(
                    "Failed to execute terminal command: ",
                    e.getMessage()
            );

            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
        }
    }
}