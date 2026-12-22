package day03;

import java.util.Scanner;

public class ParcelDeliveryPriority {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fragile = sc.nextLine();
        String perishable = sc.nextLine();
        String express = sc.nextLine();
        int distance = sc.nextInt();

        int score = 0;

        if (fragile.toLowerCase().equals("yes")) score = score + 40;
        if (perishable.toLowerCase().equals("yes")) score = score + 50;
        if (express.toLowerCase().equals("yes")) score = score + 30;
        if (distance > 200) score = score + 20;

        String tier;

        if (score >= 80) {
            tier = "Tier-1 Urgent";
        } else if (score >= 40) {
            tier = "Tier-2 Fast";
        } else {
            tier = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + score + " | Tier: " + tier);
    }
}

