package com.gla.string.Level1;

import java.util.Scanner;

public class LowerCase {

    // Method to convert text to lowercase using ASCII logic
    public static String makeLowerCase(String text) {

        String newText = "";

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            // if character is uppercase, convert it
            if (ch >= 'A' && ch <= 'Z') {
                ch = (char)(ch + 32);   // difference between capital and small is 32
            }

            newText = newText + ch;
        }

        return newText;
    }

    // Method to compare two strings using charAt()
    public static boolean checkEqual(String s1, String s2) {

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

        System.out.println("Enter complete text:");
        String input = sc.nextLine();

        // using our method
        String myResult = makeLowerCase(input);

        // using built-in method
        String builtInResult = input.toLowerCase();

        // comparing both results
        boolean same = checkEqual(myResult, builtInResult);

        System.out.println("Lowercase using our method: " + myResult);
        System.out.println("Lowercase using built-in method: " + builtInResult);
        System.out.println("Both results are same? " + same);

        sc.close();
    }
}

