package ChatBot;

import java.util.Scanner;

public class ChatBot {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        greet();
        askName(input);
    }

    private static void greet() {
        System.out.println("Hello! My name is Byte.");
        System.out.println("I was created in 2026.");
    }

    private static void askName(Scanner input) {
        System.out.println("Please, remind me your name.");
        String name = input.nextLine();
        System.out.println("What a great name you have, " + name + "!");
    }
}
