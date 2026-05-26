package com.example.flyweight;

import java.util.Objects;

public class ConcreteCharacter implements Character {

    private final char symbol;
    private final String fontFamily;

    public ConcreteCharacter(char symbol, String fontFamily) {
        this.symbol = symbol;
        this.fontFamily = Objects.requireNonNull(fontFamily, "fontFamily não pode ser nulo");
    }

    @Override
    public String draw(int x, int y, int fontSize) {
        return String.format("Desenhando '%c' [fonte=%s] em (%d,%d) tamanho=%d",
                symbol, fontFamily, x, y, fontSize);
    }

    @Override
    public char getSymbol() {
        return symbol;
    }

    @Override
    public String getFontFamily() {
        return fontFamily;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ConcreteCharacter)) return false;
        ConcreteCharacter that = (ConcreteCharacter) o;
        return symbol == that.symbol && fontFamily.equals(that.fontFamily);
    }

    @Override
    public int hashCode() {
        return Objects.hash(symbol, fontFamily);
    }

    @Override
    public String toString() {
        return "ConcreteCharacter{symbol=" + symbol + ", fontFamily='" + fontFamily + "'}";
    }
}
