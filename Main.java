package org.multigenesys;

public class Main {
    // java test 0002
    static void NumberPyramid() {

        int n = 5;

        for (int i = 1; i <= n; i++) {

            // Print leading spaces
            for (int j = i; j < n; j++) {
                System.out.print("  ");
            }

            // Print increasing numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }

            // Print decreasing numbers
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j + " ");
            }

            System.out.println();
        }
    }


    public static void main(String[] args) {
        NumberPyramid();
    }
}