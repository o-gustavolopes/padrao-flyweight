package com.example.flyweight;

import java.util.ArrayList;
import java.util.List;

public class Document {

    private static final class PlacedCharacter {
        final Character character;
        final int x;
        final int y;
        final int fontSize;

        PlacedCharacter(Character character, int x, int y, int fontSize) {
            this.character = character;
            this.x = x;
            this.y = y;
            this.fontSize = fontSize;
        }
    }

    private final CharacterFactory factory;
    private final List<PlacedCharacter> characters = new ArrayList<>();

    public Document(CharacterFactory factory) {
        this.factory = factory;
    }

    public void addCharacter(char symbol, String fontFamily, int x, int y, int fontSize) {
        Character character = factory.getCharacter(symbol, fontFamily);
        characters.add(new PlacedCharacter(character, x, y, fontSize));
    }

    public List<String> render() {
        List<String> output = new ArrayList<>(characters.size());
        for (PlacedCharacter pc : characters) {
            output.add(pc.character.draw(pc.x, pc.y, pc.fontSize));
        }
        return output;
    }

    public int totalCharacters() {
        return characters.size();
    }

    public int uniqueFlyweights() {
        return factory.getCacheSize();
    }
}
