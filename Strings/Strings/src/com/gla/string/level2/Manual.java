package com.gla.string.level2;

import java.util.Scanner;

public class Manual {

    public static int[] findTrimIndexes(String text) {

        int start = 0;
        int end = text.length() - 1;

        while (start < text.length() && text.charAt(start) == ' ') {
            start++;
        }

        while (end >= 0 && text.charAt(end) == ' ') {
            end--;
        }

        return new int[]{start, end};
    }

    public static String createSubstring(String text, int start, int end) {

        String result = "";

        for (int i = start; i <= end; i++) {
            result += text.charAt(i);
        }

        return result;
    }

    public static boolean compareStrings(String s1, String s2) {

        if (s1.length() != s2.length()) {
            return false;
        }

        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter text with spaces:");
        String input = sc.nextLine();

        int[] indexes = findTrimIndexes(input);

        String myTrim = "";

        if (indexes[0] <= indexes[1]) {
            myTrim = createSubstring(input, indexes[0], indexes[1]);
        }

        String builtInTrim = input.trim();

        boolean same = compareStrings(myTrim, builtInTrim);

        System.out.println("Trim using user-defined method: \"" + myTrim + "\"");
        System.out.println("Trim using built-in trim(): \"" + builtInTrim + "\"");
        System.out.println("Are both results same? " + same);

        sc.close();
    }
}
