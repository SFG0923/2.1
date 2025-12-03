package org.example;

public class StringProcessor {

    public static String copyString(String s, int N) {
        if (N < 0) {
            throw new IllegalArgumentException("N не может быть отрицательным");
        }
        if (N == 0 || s == null) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < N; i++) {
            result.append(s);
        }
        return result.toString();
    }

    public static int countOccurrences(String source, String target) {
        if (target == null || target.isEmpty()) {
            throw new IllegalArgumentException("Целевая строка не может быть null или пустой");
        }
        if (source == null || source.isEmpty()) {
            return 0;
        }

        int count = 0;
        int index = 0;
        while ((index = source.indexOf(target, index)) != -1) {
            count++;
            index += 1;
        }
        return count;
    }

    public static String replaceDigitsWithWords(String s) {
        if (s == null || s.isEmpty()) {
            return s;
        }

        StringBuilder result = new StringBuilder();
        for (char c : s.toCharArray()) {
            switch (c) {
                case '1':
                    result.append("один");
                    break;
                case '2':
                    result.append("два");
                    break;
                case '3':
                    result.append("три");
                    break;
                default:
                    result.append(c);
            }
        }
        return result.toString();
    }
    public static void removeEverySecondChar(StringBuilder sb) {
        if (sb == null || sb.length() <= 1) {
            return;
        }

        int writeIndex = 1;
        for (int readIndex = 2; readIndex < sb.length(); readIndex += 2) {
            sb.setCharAt(writeIndex, sb.charAt(readIndex));
            writeIndex++;
        }
        sb.setLength(writeIndex);
    }


}