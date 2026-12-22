package day04;

import java.util.Scanner;

public class SaddlePointinMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] a = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        boolean f = false;

        for (int i = 0; i < rows; i++) {
            int min = a[i][0];
            int col = 0;
            // Find minimum in row
            for (int j = 1; j < rows; j++) {
                if (a[i][j] < min) {
                    min = a[i][j];
                    col = j;
                }
            }
            // Check maximum in column
            boolean isMax = true;
            for (int k = 0; k < cols; k++) {
                if (a[k][col] > min) {
                    isMax = false;
                    break;
                }
            }

            if (isMax) {
                System.out.println("Saddle Point: " + min);
                f = true;
            }
        }
        if (!f) {
            System.out.println("not found");
        }
    }
}
