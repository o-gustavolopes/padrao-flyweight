package com.example.flyweight;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        CharacterFactory factory = new CharacterFactory();
        Document document = new Document(factory);

        String text = "ABRACADABRA";
        String fontFamily = "Arial";

        int x = 0;
        for (char c : text.toCharArray()) {
            document.addCharacter(c, fontFamily, x, 100, 12);
            x += 10;
        }

        // Acrescenta a mesma palavra em outra fonte
        x = 0;
        for (char c : "ABRA".toCharArray()) {
            document.addCharacter(c, "Times", x, 200, 14);
            x += 12;
        }

        System.out.println("=== Renderização do documento ===");
        List<String> rendered = document.render();
        for (String line : rendered) {
            System.out.println(line);
        }

        System.out.println();
        System.out.println("=== Estatísticas ===");
        System.out.println("Total de caracteres colocados: " + document.totalCharacters());
        System.out.println("Flyweights únicos em cache:    " + document.uniqueFlyweights());
        System.out.println("Economia: usando " + document.uniqueFlyweights()
                + " objetos para representar " + document.totalCharacters() + " caracteres.");
    }
}
