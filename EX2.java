package TP;

import java.util.Arrays;
import java.util.Scanner;

public class EX2 {
    public static void sortByBubble(int a[]) {
        int size = a.length;
        for (int x = 0; x < size - 1; x++) {
            for (int y = 0; y < size - 1 - x; y++) {
                if (a[y] > a[y + 1]) {
                    int temp = a[y];
                    a[y] = a[y + 1];
                    a[y + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a[] = new int[10];

        System.out.println("Enter 10 integers:");

        for (int i = 0; i < 10; i++) {
            a[i] = input.nextInt();
        }

        System.out.println(Arrays.toString(a));
        sortByBubble(a);
        System.out.println(Arrays.toString(a));

        input.close();
    }
}
