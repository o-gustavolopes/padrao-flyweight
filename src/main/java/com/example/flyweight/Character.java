package com.example.flyweight;

public interface Character {

    String draw(int x, int y, int fontSize);

    char getSymbol();

    String getFontFamily();
}
