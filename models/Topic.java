package models;

import java.io.Serializable;

public class Topic implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String name;
    private final String description;

    public Topic(String name, String description) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Topic name cannot be empty.");
        }
        this.name = name.trim();
        this.description = description == null ? "" : description.trim();
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}
