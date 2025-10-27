package com.codegnan.patterns;

public class Hollow_rectangle {

	public static void main(String[] args) {
        int rows = 6;
        int cols = 6;

        // outer loop for rows
        for (int i = 1; i <= rows; i++) {

            // inner loop for columns
            for (int j = 1; j <= cols; j++) {

                // print star for border rows and columns
                if (i == 1 || i == rows || j == 1 || j == cols) {
                    System.out.print("*");
                } else {
                    // print space for hollow area
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }
}
