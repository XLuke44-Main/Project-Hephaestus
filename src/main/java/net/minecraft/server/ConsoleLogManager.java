package net.minecraft.server;

import legacyminecraft.hephaestus.HephaestusConfig;
import org.bukkit.craftbukkit.util.ShortConsoleLogFormatter;
import org.bukkit.craftbukkit.util.TerminalConsoleHandler;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.logging.*;

public class ConsoleLogManager {

    public static Logger a = Logger.getLogger("Minecraft");
    public static Logger global = Logger.getLogger("");  

    public ConsoleLogManager() {
    }

    public static void init(MinecraftServer server) {
        ConsoleLogFormatter consolelogformatter = new ConsoleLogFormatter();

        a.setUseParentHandlers(false);

        ConsoleHandler consolehandler = new TerminalConsoleHandler(server.reader);

        for (Handler handler : global.getHandlers()) {
            global.removeHandler(handler);
        }

        consolehandler.setFormatter(new ShortConsoleLogFormatter(server));
        global.addHandler(consolehandler);

        a.addHandler(consolehandler);

        try {

            FileHandler filehandler;
            if ((boolean) HephaestusConfig.getInstance().getConfigOption("settings.per-day-log-file.enabled")) {

                if ((boolean) HephaestusConfig.getInstance().getConfigOption("settings.per-day-log-file.latest-log.enabled")) {
                    String latestLogFileName = "latest";
                    File log = new File("." + File.separator + "logs" + File.separator);
                    log.getParentFile().mkdirs();
                    log.mkdirs();
                    filehandler = new FileHandler("." + File.separator + "logs" + File.separator + latestLogFileName + ".log", true);
                } else {

                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                    String logfile = LocalDate.now().format(formatter);
                    File log = new File("." + File.separator + "logs" + File.separator);
                    log.getParentFile().mkdirs();
                    log.mkdirs();
                    filehandler = new FileHandler("." + File.separator + "logs" + File.separator + logfile + ".log", true);
                }
            } else {

                String pattern = (String) server.options.valueOf("log-pattern");
                int limit = ((Integer) server.options.valueOf("log-limit")).intValue();
                int count = ((Integer) server.options.valueOf("log-count")).intValue();
                boolean append = ((Boolean) server.options.valueOf("log-append")).booleanValue();
                filehandler = new FileHandler(pattern, limit, count, append);

            }

            filehandler.setFormatter(consolelogformatter);
            a.addHandler(filehandler);
            global.addHandler(filehandler);  
        } catch (Exception exception) {
            a.log(Level.WARNING, "Failed to log to server.log", exception);
        }
    }
}
