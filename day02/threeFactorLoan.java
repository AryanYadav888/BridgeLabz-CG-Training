package day02;
import java.util.*;

public class threeFactorLoan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int cr_score = sc.nextInt();
        double income = sc.nextDouble();
        double debt = sc.nextDouble();

        String res;

        if (cr_score < 600) {
            res = "Rejected";
        }
        else if (cr_score >= 750 && debt <= 40) {
            res = "Approved (Prime 9.0%)";
        }
        else if (cr_score >= 600 && cr_score <= 749 && debt <= 35 && income >= 400000) {
            res = "Approved (Standard 11.5%)";
        }
        else {
            res = "Manual Review";
        }
        System.out.println("Loan Decision: " + res);
        sc.close();
    }
}
