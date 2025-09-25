package com.pluralsight;

import java.util.Scanner;

public class SandwichShop {
    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        System.out.println("Welcome to the shop! Please select a sandwich size: \n (1) Regular - $5.45 \n (2) Large - $8.95");
        String sandwichChoice = keyboard.nextLine();
        keyboard.nextLine();

        // initializing the sandwich price var with a starting value so it can be used later
        double sandwichPrice = 0.0;
        if (sandwichChoice.equals("1")) {
            sandwichPrice = 5.45;
        } else if (sandwichChoice.equals("2")) {
            sandwichPrice = 8.95;
        }

        System.out.println("Thanks, now please enter your age to see if you get a discount: ");
        int customerAge = keyboard.nextInt();

        double finalPrice = sandwichPrice;
        if (customerAge <= 17) {
            finalPrice = sandwichPrice * 0.9;
        } else if (customerAge >= 65 ) {
            finalPrice = sandwichPrice * 0.8;
        }
        System.out.printf("Your total cost is: $%.2f\n", finalPrice);

    }
}
