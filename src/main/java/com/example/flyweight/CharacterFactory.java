package com.example.flyweight;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class CharacterFactory {

    private final Map<String, Character> cache = new HashMap<>();

    public Character getCharacter(char symbol, String fontFamily) {
        String key = buildKey(symbol, fontFamily);
        Character character = cache.get(key);
        if (character == null) {
            character = new ConcreteCharacter(symbol, fontFamily);
            cache.put(key, character);
        }
        return character;
    }

    public int getCacheSize() {
        return cache.size();
    }

    public Map<String, Character> getCacheSnapshot() {
        return Collections.unmodifiableMap(new HashMap<>(cache));
    }

    public void clear() {
        cache.clear();
    }

    private String buildKey(char symbol, String fontFamily) {
        return symbol + "@" + fontFamily;
    }
}
