package day03;

import java.util.Scanner;

public class UniversityStandingScore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();

        double pre = (m1 + m2 + m3) / 3.0;
        double score = pre/10.0;

        String standing;

        if(m1 < 40 || m2 < 40 || m3 < 40) {
            standing = "Fail";
        } else if(score >= 8.5 && m1 >= 50 && m2 >= 50 && m3 >= 50){
            standing = "First Division with Distinction";
        } else if(score >= 6.0){
            standing = "First Division";
        } else if(score >= 4.0){
            standing = "Pass";
        } else {
            standing = "Fail";
        }

        System.out.println("Percentage: " + pre);
        System.out.println("score: " + score);
        System.out.println("standing: " + standing);
    }
}
