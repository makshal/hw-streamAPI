package main;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 5, 16, -1, -2, 0, 32, 3, 5, 8, 23, 4);
        List<Integer> positiveNumbers = new ArrayList<>();
        List<Integer> evenNumbers = new ArrayList<>();

        for (int num : numbers) {
            if (num >= 0) {
                positiveNumbers.add(num);
            }
        }

        for (int num : positiveNumbers) {
            if (num % 2 == 0) {
                evenNumbers.add(num);
            }
        }

        Collections.sort(evenNumbers);

        for (int num : evenNumbers) {
            System.out.print(num + " ");
        }
    }
}
