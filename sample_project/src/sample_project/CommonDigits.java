package sample_project;

import java.util.HashSet;

public class CommonDigits {
    public static void main(String[] args) {
        int num1 = 36;
        int num2 = 67;

        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();

        // Extract digits of num1
        while (num1 > 0) {
            set1.add(num1 % 10);
            num1 /= 10;
        }

        // Extract digits of num2
        while (num2 > 0) {
            set2.add(num2 % 10);
            num2 /= 10;
        }

        // Retain common digits
        set1.retainAll(set2);

        System.out.println("Common digits: " + set1);
    }
}
