package org.bukkit.plugin;

public class UnknownDependencyException extends Exception {

    private static final long serialVersionUID = 5721389371901775894L;
    private final Throwable cause;
    private final String message;

    public UnknownDependencyException(Throwable throwable) {
        this(throwable, "Unknown dependency");
    }

    public UnknownDependencyException(final String message) {
        this(null, message);
    }

    public UnknownDependencyException(final Throwable throwable, final String message) {
        this.cause = null;
        this.message = message;
    }

    public UnknownDependencyException() {
        this(null, "Unknown dependency");
    }

    @Override
    public Throwable getCause() {
        return cause;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
