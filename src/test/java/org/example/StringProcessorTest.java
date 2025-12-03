package org.example;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class StringProcessorTest {

    @Test
    public void testCopyString() {
        assertEquals("aaa", StringProcessor.copyString("a", 3));
        assertEquals("", StringProcessor.copyString("abc", 0));
        assertEquals("", StringProcessor.copyString("", 5));
        assertEquals("hellohello", StringProcessor.copyString("hello", 2));

    }

    @Test
    public void testCountOccurrences() {
        assertEquals(2, StringProcessor.countOccurrences("hello world hello", "hello"));
        assertEquals(3, StringProcessor.countOccurrences("abababa", "aba"));
        assertEquals(0, StringProcessor.countOccurrences("abc", "xyz"));
        assertEquals(0, StringProcessor.countOccurrences("", "test"));


    }

    @Test
    public void testReplaceDigitsWithWords() {
        assertEquals("одиндватри", StringProcessor.replaceDigitsWithWords("123"));
        assertEquals("aодинbдваcтриd", StringProcessor.replaceDigitsWithWords("a1b2c3d"));
        assertEquals("abc", StringProcessor.replaceDigitsWithWords("abc"));
        assertEquals("", StringProcessor.replaceDigitsWithWords(""));

    }

    @Test
    public void testRemoveEverySecondChar() {
        StringBuilder sb1 = new StringBuilder("abcdef");
        StringProcessor.removeEverySecondChar(sb1);
        assertEquals("ace", sb1.toString());

        StringBuilder sb2 = new StringBuilder("a");
        StringProcessor.removeEverySecondChar(sb2);
        assertEquals("a", sb2.toString());

        StringBuilder sb3 = new StringBuilder("ab");
        StringProcessor.removeEverySecondChar(sb3);
        assertEquals("a", sb3.toString());

        StringProcessor.removeEverySecondChar(null);

    }


}