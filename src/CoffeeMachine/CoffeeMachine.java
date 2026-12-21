package CoffeeMachine;

import java.util.Scanner;

public class CoffeeMachine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Write how many ml of water the coffee machine has:");
        int water = input.nextInt();
        System.out.println("Write how many ml of milk the coffee machine has:");
        int milk = input.nextInt();
        System.out.println("Write how many grams of coffee beans the coffee machine has:");
        int beans = input.nextInt();
        System.out.println("Write how many cups of coffee you will need:");
        int cups = input.nextInt();
        int capacity = Math.min(water / 200, Math.min(milk / 50, beans / 15));
        if (capacity < cups) {
            System.out.println("No, I can make only " + capacity + " cups of coffee");
        } else {
            String extra = capacity == cups ? "" : " (and even " + (capacity - cups) + " more than that)";
            System.out.println("Yes, I can make that amount of coffee" + extra);
        }
    }
}

