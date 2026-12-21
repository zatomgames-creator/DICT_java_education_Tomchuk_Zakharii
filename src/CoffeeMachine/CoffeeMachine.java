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

    private enum State {
        ACTION("Write action (buy, fill, take, remaining, exit):"),
        DRINK("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino, back – to main menu:"),
        WATER("Write how many ml of water do you want to add:"),
        MILK("Write how many ml of milk do you want to add:"),
        BEANS("Write how many grams of coffee beans do you want to add:"),
        CUPS("Write how many disposable cups of coffee do you want to add:"),
        OFF("");

        private final String prompt;

        State(String prompt) {
            this.prompt = prompt;
        }
    }

    private State state = State.ACTION;

    public void accept(String line) {
        String value = line.trim();
        switch (state) {
            case ACTION -> {
                switch (value) {
                    case "buy" -> state = State.DRINK;
                    case "fill" -> state = State.WATER;
                    case "take" -> stock.take();
                    case "remaining" -> stock.remaining();
                    case "exit" -> state = State.OFF;
                    default -> System.out.println("Unknown action.");
                }
            }
            case DRINK -> {
                if (value.equals("back")) {
                    state = State.ACTION;
                } else if (value.matches("[123]")) {
                    buy(value);
                    state = State.ACTION;
                }
            }
            case WATER, MILK, BEANS, CUPS -> fill(value);
            case OFF -> { }
        }
    }

    private void fill(String value) {
        try {
            int amount = Integer.parseInt(value);
            if (amount < 0) throw new NumberFormatException();
            switch (state) {
                case WATER -> {
                    stock.water = Math.addExact(stock.water, amount);
                    state = State.MILK;
                }
                case MILK -> {
                    stock.milk = Math.addExact(stock.milk, amount);
                    state = State.BEANS;
                }
                case BEANS -> {
                    stock.beans = Math.addExact(stock.beans, amount);
                    state = State.CUPS;
                }
                case CUPS -> {
                    stock.cups = Math.addExact(stock.cups, amount);
                    state = State.ACTION;
                }
                default -> throw new IllegalStateException();
            }
        } catch (NumberFormatException | ArithmeticException e) {
            System.out.println("Enter a valid non-negative whole number.");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        CoffeeMachine machine = new CoffeeMachine();
        while (machine.state != State.OFF) {
            System.out.println(machine.state.prompt);
            if (!input.hasNextLine()) break;
            machine.accept(input.nextLine());
        }
    }
}
