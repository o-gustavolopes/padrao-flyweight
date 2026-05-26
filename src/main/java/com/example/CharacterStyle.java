package com.example;

public interface CharacterStyle {
    void render(char symbol, int position);

    String getFont();
    int getSize();
    String getColor();
}
