package com.gla.string.level2;
import java.util.Scanner;
public class SplitText {
    public static int findLength(String text) {
        int count = 0;
        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (Exception e) {
            return count;
        }
    }
    public static String[] mySplit(String text) {
        int length = findLength(text);
        int wordCount = 1;
        for (int i = 0; i < length; i++) {
            if (text.charAt(i) == ' ') {
                wordCount++;
            }
        }
        int[] spaceIndex = new int[wordCount - 1];
        int index = 0;
        for (int i = 0; i < length; i++) {
            if (text.charAt(i) == ' ') {
                spaceIndex[index++] = i;
            }
        }
        String[] words = new String[wordCount];
        int start = 0;
        for (int i = 0; i < wordCount; i++) {
            int end;
            if (i == wordCount - 1) {
                end = length;
            } else {
                end = spaceIndex[i];
            }
            String word = "";
            for (int j = start; j < end; j++) {
                word = word + text.charAt(j);
            }
            words[i] = word;
            start = end + 1;
        }
        return words;
    }
    public static boolean compareArrays(String[] arr1, String[] arr2) {
        if (arr1.length != arr2.length) {
            return false;
        }
        for (int i = 0; i < arr1.length; i++) {
            if (!arr1[i].equals(arr2[i])) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter complete text:");
        String input = sc.nextLine();
        String[] myResult = mySplit(input);
        String[] builtInResult = input.split(" ");
        boolean same = compareArrays(myResult, builtInResult);
        System.out.println("\nWords using user-defined method:");
        for (String word : myResult) {
            System.out.println(word);
        }
        System.out.println("\nWords using built-in split():");
        for (String word : builtInResult) {
            System.out.println(word);
        }
        System.out.println("\nAre both results same? " + same);
        sc.close();
    }
}
