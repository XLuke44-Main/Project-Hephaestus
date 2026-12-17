package legacyminecraft.hephaestus.util;

import org.bukkit.Bukkit;
import legacyminecraft.hephaestus.HephaestusPlugin;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import java.util.logging.*;

public class ServerLogRotator {
    private final String latestLogFileName;
    private final Logger logger;

    public ServerLogRotator(String latestLogFileName) {
        this.latestLogFileName = latestLogFileName;
        this.logger = Logger.getLogger("Minecraft");
    }

    private boolean isToday(String date) {
    String[] dateParts = date.split("-");
        LocalDateTime logLineDateTime = LocalDateTime.of(Integer.parseInt(dateParts[0]), Integer.parseInt(dateParts[1]), Integer.parseInt(dateParts[2]), 0, 0, 0);
        LocalDateTime now = LocalDateTime.now();
        return logLineDateTime.getYear() == now.getYear() && logLineDateTime.getMonthValue() == now.getMonthValue() && logLineDateTime.getDayOfMonth() == now.getDayOfMonth();
    }

    private void archiveLine(String[] parts) {

        try {

            String date = parts[0];
            String time = parts[1];
            String logLevel = parts[2];
            String message = String.join(" ", Arrays.copyOfRange(parts, 3, parts.length));

            File logFile = new File("." + File.separator + "logs" + File.separator + date + ".log");
            if (!logFile.exists()) {
                logFile.createNewFile();
            }

            FileWriter fileWriter = new FileWriter(logFile, true);
            PrintWriter writer = new PrintWriter(fileWriter);
            writer.println(date + " " + time + " " + logLevel + " " + message);
            writer.close();

        } catch (IOException e) {
            logger.log(Level.SEVERE, "[Hephaestus]  Failed to create new log file!");
            logger.log(Level.SEVERE, e.toString());
        }
    }

    private void buildHistoricalLogsFromLatestLogFile() {

        logger.log(Level.INFO, "[Hephaestus] Building logs from latest.log...");

        try {

            File latestLog = new File("." + File.separator + "logs" + File.separator + this.latestLogFileName + ".log");
            if (!latestLog.exists()) {
                logger.log(Level.INFO, "[Hephaestus] No logs to build from latest.log!");
                return;
            }

            String content = new String(Files.readAllBytes(latestLog.toPath()));
            String[] lines = content.split("\n");

            StringBuilder todayLogs = new StringBuilder();

            for (String line : lines) {

                String[] splitLine = line.split(" ");
                if (splitLine.length < 3) {  
                    continue;
                }

                if (!splitLine[0].matches("\\d{4}-\\d{2}-\\d{2}")) {
                    continue;
                }

                if (isToday(splitLine[0])) {
                    todayLogs.append(line).append("\n");
                    continue;
                }

                archiveLine(splitLine);

            }

            FileWriter fileWriter = new FileWriter(latestLog);
            PrintWriter writer = new PrintWriter(fileWriter);
            writer.print(todayLogs);
            writer.close();

            logger.log(Level.INFO, "[Hephaestus] Logs built from latest.log!");

        } catch (Exception e) {
            logger.log(Level.SEVERE, "[Hephaestus] Failed to build logs from latest.log!");
            logger.log(Level.SEVERE, e.toString());
        }
    }

    public void start() {

        ZonedDateTime now = ZonedDateTime.now();
        ZonedDateTime nextRun = now.withHour(0).withMinute(0).withSecond(0).withNano(0);
        if(now.compareTo(nextRun) > 0)
            nextRun = nextRun.plusDays(1);
        Duration duration = Duration.between(now, nextRun);
        long initialDelay = duration.getSeconds();
        long period = TimeUnit.DAYS.toSeconds(1);

        buildHistoricalLogsFromLatestLogFile();

        logger.log(Level.INFO, "[Hephaestus] Log rotation task scheduled for run in " + initialDelay + " seconds, and then every " + period + " seconds.");
        logger.log(Level.INFO, "[Hephaestus] If latest.log contains logs from earlier, not previously archived dates, they will be archived to the appropriate log files " +
                               "upon first run of the log rotation task. If log files already exist for these dates, the logs will be appended to the existing log files!");
        Bukkit.getScheduler().scheduleAsyncRepeatingTask(new HephaestusPlugin(), this::buildHistoricalLogsFromLatestLogFile, (initialDelay + 1) * 20, period * 20);
    }
}
