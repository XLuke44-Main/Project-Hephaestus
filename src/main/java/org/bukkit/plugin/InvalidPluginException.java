package org.bukkit.plugin;

public class InvalidPluginException extends Exception {
    private static final long serialVersionUID = -8242141640709409542L;
    private final Throwable cause;

    public InvalidPluginException(Throwable throwable) {
        cause = throwable;
    }

    public InvalidPluginException() {
        cause = null;
    }

    @Override
    public Throwable getCause() {
        return cause;
    }
}
