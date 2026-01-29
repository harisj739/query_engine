package com.example.segmentengine.ast;

import java.util.HashMap;
import java.util.Map;

public enum Field {
    AGE(new String[]{"age"}, Integer.class),
    COUNTRY(new String[]{"country"}, String.class),
    SCORE(new String[]{"score"}, Integer.class),
    IS_ACTIVE(new String[]{"isActive", "is_active"}, Boolean.class);

    private static final Map<String, Field> BY_NAME = buildLookup();

    private final String[] names;
    private final Class<?> type;

    Field(String[] names, Class<?> type) {
        this.names = names;
        this.type = type;
    }

    public String getName() {
        return names[0];
    }

    public Class<?> getType() {
        return type;
    }

    public static Field fromName(String name) {
        if (name == null) {
            return null;
        }
        return BY_NAME.get(name.trim());
    }

    private static Map<String, Field> buildLookup() {
        Map<String, Field> lookup = new HashMap<>();
        for (Field field : values()) {
            for (String name : field.names) {
                lookup.put(name, field);
            }
        }
        return lookup;
    }
}
