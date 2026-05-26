package com.example.flyweight;

import static com.example.flyweight.TestRunner.assertEquals;
import static com.example.flyweight.TestRunner.assertNotNull;
import static com.example.flyweight.TestRunner.assertNotSame;
import static com.example.flyweight.TestRunner.assertSame;
import static com.example.flyweight.TestRunner.assertTrue;

import java.util.List;

public class FlyweightTests {

    public void testFactoryReturnsSameInstanceForSameKey() {
        CharacterFactory factory = new CharacterFactory();
        Character a1 = factory.getCharacter('A', "Arial");
        Character a2 = factory.getCharacter('A', "Arial");
        assertSame(a1, a2, "A fábrica deveria reutilizar o mesmo flyweight");
    }

    public void testFactoryReturnsDifferentInstanceForDifferentSymbol() {
        CharacterFactory factory = new CharacterFactory();
        Character a = factory.getCharacter('A', "Arial");
        Character b = factory.getCharacter('B', "Arial");
        assertNotSame(a, b, "Símbolos diferentes deveriam ser flyweights diferentes");
    }

    public void testFactoryReturnsDifferentInstanceForDifferentFont() {
        CharacterFactory factory = new CharacterFactory();
        Character arial = factory.getCharacter('A', "Arial");
        Character times = factory.getCharacter('A', "Times");
        assertNotSame(arial, times, "Mesma letra com fontes diferentes = flyweights distintos");
    }

    public void testCacheSizeGrowsOnlyForNewKeys() {
        CharacterFactory factory = new CharacterFactory();
        assertEquals(0, factory.getCacheSize(), "Cache começa vazia");
        factory.getCharacter('A', "Arial");
        assertEquals(1, factory.getCacheSize(), "Primeira inserção");
        factory.getCharacter('A', "Arial"); // repetida
        assertEquals(1, factory.getCacheSize(), "Repetida não deveria aumentar");
        factory.getCharacter('B', "Arial");
        assertEquals(2, factory.getCacheSize(), "Símbolo novo aumenta");
        factory.getCharacter('A', "Times");
        assertEquals(3, factory.getCacheSize(), "Fonte nova aumenta");
    }

    public void testDocumentReusesFlyweights() {
        CharacterFactory factory = new CharacterFactory();
        Document doc = new Document(factory);
        String text = "ABRACADABRA"; // 5 únicos: A B R C D
        for (int i = 0; i < text.length(); i++) {
            doc.addCharacter(text.charAt(i), "Arial", i * 10, 0, 12);
        }
        assertEquals(11, doc.totalCharacters(), "Total de caracteres colocados");
        assertEquals(5, doc.uniqueFlyweights(), "Flyweights únicos: A B R C D");
    }

    public void testRenderingReflectsExtrinsicState() {
        CharacterFactory factory = new CharacterFactory();
        Document doc = new Document(factory);
        doc.addCharacter('X', "Arial", 10, 20, 12);
        doc.addCharacter('X', "Arial", 30, 40, 18);

        List<String> output = doc.render();
        assertEquals(2, output.size(), "Duas linhas renderizadas");
        assertTrue(output.get(0).contains("(10,20)"), "Posição da primeira deve aparecer");
        assertTrue(output.get(0).contains("tamanho=12"), "Tamanho da primeira");
        assertTrue(output.get(1).contains("(30,40)"), "Posição da segunda");
        assertTrue(output.get(1).contains("tamanho=18"), "Tamanho da segunda");
        // O flyweight subjacente deve ser o mesmo
        assertEquals(1, doc.uniqueFlyweights(), "Mesmo flyweight reutilizado");
    }

    public void testIntrinsicStateAccessors() {
        CharacterFactory factory = new CharacterFactory();
        Character c = factory.getCharacter('Z', "Courier");
        assertEquals('Z', c.getSymbol(), "Símbolo");
        assertEquals("Courier", c.getFontFamily(), "Fonte");
    }

    public void testClearEmptiesCache() {
        CharacterFactory factory = new CharacterFactory();
        factory.getCharacter('A', "Arial");
        factory.getCharacter('B', "Arial");
        assertTrue(factory.getCacheSize() > 0, "Cache populada");
        factory.clear();
        assertEquals(0, factory.getCacheSize(), "Cache vazia após clear");
    }

    public void testCacheSnapshotContainsEntries() {
        CharacterFactory factory = new CharacterFactory();
        factory.getCharacter('A', "Arial");
        factory.getCharacter('B', "Times");
        assertNotNull(factory.getCacheSnapshot().get("A@Arial"), "Entrada A@Arial");
        assertNotNull(factory.getCacheSnapshot().get("B@Times"), "Entrada B@Times");
    }

    public static void main(String[] args) {
        int code = TestRunner.run(FlyweightTests.class);
        System.exit(code);
    }
}
