package org.bukkit.plugin;

public class AuthorNagException extends RuntimeException {
    private final String message;

    public AuthorNagException(final String message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
