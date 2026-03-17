package com.gla.string.level2;
import java.util.Scanner;

public class ShortestLongest {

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

        String[] words = new String[wordCount];
        int start = 0;
        int index = 0;

        for (int i = 0; i <= length; i++) {
            if (i == length || text.charAt(i) == ' ') {
                String word = "";
                for (int j = start; j < i; j++) {
                    word += text.charAt(j);
                }
                words[index++] = word;
                start = i + 1;
            }
        }
        return words;
    }

    public static String[][] create2D(String[] words) {
        String[][] data = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {
            int len = findLength(words[i]);
            data[i][0] = words[i];
            data[i][1] = String.valueOf(len);
        }
        return data;
    }

    public static int[] findMinMax(String[][] data) {
        int minIndex = 0;
        int maxIndex = 0;

        int min = Integer.parseInt(data[0][1]);
        int max = Integer.parseInt(data[0][1]);

        for (int i = 1; i < data.length; i++) {
            int length = Integer.parseInt(data[i][1]);

            if (length < min) {
                min = length;
                minIndex = i;
            }

            if (length > max) {
                max = length;
                maxIndex = i;
            }
        }

        return new int[]{minIndex, maxIndex};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter complete text:");
        String input = sc.nextLine();

        String[] words = mySplit(input);
        String[][] table = create2D(words);
        int[] result = findMinMax(table);

        System.out.println("Shortest Word: " + table[result[0]][0] +
                " (Length: " + table[result[0]][1] + ")");

        System.out.println("Longest Word: " + table[result[1]][0] +
                " (Length: " + table[result[1]][1] + ")");

        sc.close();
    }
}

