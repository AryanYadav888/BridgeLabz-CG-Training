package day03;

import java.util.Scanner;

public class WaterSupplyCommercialBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int use = sc.nextInt();
        double charge;
        if(use <= 20){
            charge = use * 15;
        }else if (use <= 50) {
            charge = (20 * 15) + (use - 20) * 28;
        } else {
            charge = (20 * 15) + (30 * 28) + (use - 50) * 42;
        }

        double rebate = 0;
        double levy = 0;

        if(use < 15) rebate = 100;
        else if(use > 60) {
            levy = charge * 12 / 100 ;
        }

        double total = charge + levy - rebate;

        System.out.printf("Usage Charge: Rs ", charge);

        if (levy > 0) {
            System.out.printf(" | Levy: Rs ", levy);
        }

        System.out.printf(" | Total: Rs ", total);
    }
}
