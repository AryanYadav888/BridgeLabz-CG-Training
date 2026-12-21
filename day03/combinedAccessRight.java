package day03;

import java.util.Scanner;

public class combinedAccessRight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int permission = sc.nextInt();

        boolean cflagView = (permission & 1) != 0 ? true : false;
        boolean cflagEdit = (permission & 2) != 0 ? true : false;
        boolean cflagDelete = (permission & 4) != 0 ? true : false;

        System.out.println("code "+permission+" -> "+" View: "+cflagView+
                ", Edit: "+cflagEdit+", Delete: "+cflagDelete
        );

    }
}
