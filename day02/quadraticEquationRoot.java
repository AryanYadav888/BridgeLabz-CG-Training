package day02;

import java.util.Scanner;

public class quadraticEquationRoot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        double d = 0;
        if(a!=0){
            d = b * b - 4 * a * c;
        }


        if(d > 0){
            double r1 = (-b + Math.sqrt(d)) / (2 * a);
            double r2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.printf("Root 1: ", r1);
            System.out.printf("Root 2: ", r2);
        }
        else if (d == 0) {
            double r = -b / (2 * a);

            System.out.printf("Root:", r);

        } else {
            System.out.println("Complex (No Real Roots");
        }
    }
}
