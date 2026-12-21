package CoffeeMachine;

import java.util.Scanner;

public class CoffeeMachine {
    private record Recipe(int water, int milk, int beans, int price) {}

    private static final Recipe ESPRESSO = new Recipe(250, 0, 16, 4);
    private static final Recipe LATTE = new Recipe(350, 75, 20, 7);
    private static final Recipe CAPPUCCINO = new Recipe(200, 100, 12, 6);

    private static class Stock {
        private int water = 400;
        private int milk = 540;
        private int beans = 120;
        private int cups = 9;
        private int money = 550;

        String shortage(Recipe recipe) {
            if (water < recipe.water()) return "water";
            if (milk < recipe.milk()) return "milk";
            if (beans < recipe.beans()) return "coffee beans";
            if (cups == 0) return "disposable cups";
            return null;
        }

        void dispense(Recipe recipe) {
            water -= recipe.water();
            milk -= recipe.milk();
            beans -= recipe.beans();
            cups--;
            money += recipe.price();
        }

        void remaining() {
            System.out.println("The coffee machine has:");
            System.out.println(water + " of water");
            System.out.println(milk + " of milk");
            System.out.println(beans + " of coffee beans");
            System.out.println(cups + " of disposable cups");
            System.out.println(money + " of money");
        }

        void take() {
            System.out.println("I gave you " + money);
            money = 0;
        }
    }

    private final Stock stock = new Stock();

    private void buy(String choice) {
        Recipe recipe = switch (choice) {
            case "1" -> ESPRESSO;
            case "2" -> LATTE;
            case "3" -> CAPPUCCINO;
            default -> null;
        };
        if (recipe == null) return;
        String missing = stock.shortage(recipe);
        if (missing != null) {
            System.out.println("Sorry, not enough " + missing + "!");
            return;
        }
        stock.dispense(recipe);
        System.out.println("I have enough resources, making you a coffee!");
    }

    private void fill(Scanner input) {
        System.out.println("Write how many ml of water do you want to add:");
        stock.water += Integer.parseInt(input.nextLine());
        System.out.println("Write how many ml of milk do you want to add:");
        stock.milk += Integer.parseInt(input.nextLine());
        System.out.println("Write how many grams of coffee beans do you want to add:");
        stock.beans += Integer.parseInt(input.nextLine());
        System.out.println("Write how many disposable cups of coffee do you want to add:");
        stock.cups += Integer.parseInt(input.nextLine());
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        CoffeeMachine machine = new CoffeeMachine();
        while (true) {
            System.out.println("Write action (buy, fill, take, remaining, exit):");
            if (!input.hasNextLine()) return;
            switch (input.nextLine()) {
                case "buy" -> {
                    System.out.println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino, back – to main menu:");
                    String choice = input.nextLine();
                    if (!choice.equals("back")) machine.buy(choice);
                }
                case "fill" -> machine.fill(input);
                case "take" -> machine.stock.take();
                case "remaining" -> machine.stock.remaining();
                case "exit" -> { return; }
            }
        }
    }
}
