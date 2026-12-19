package ChatBot;

import java.util.Scanner;

public class ChatBot {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        greet();
        askName(input);
        guessAge(input);
        count(input);
        quiz(input);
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

    private static void guessAge(Scanner input) {
        System.out.println("Let me guess your age.");
        System.out.println("Enter remainders of dividing your age by 3, 5 and 7.");
        int remainder3 = input.nextInt();
        int remainder5 = input.nextInt();
        int remainder7 = input.nextInt();
        int age = (remainder3 * 70 + remainder5 * 21 + remainder7 * 15) % 105;
        System.out.println("Your age is " + age + "; that's a good time to start programming!");
    }

    private static void count(Scanner input) {
        System.out.println("Now I will prove to you that I can count to any number you want!");
        int limit = input.nextInt();
        for (long i = 0; i <= limit; i++) {
            System.out.println(i + "!");
        }
    }

    private static void quiz(Scanner input) {
        System.out.println("Which Java type stores true or false?");
        System.out.println("1. int");
        System.out.println("2. boolean");
        System.out.println("3. char");
        System.out.println("4. double");
        while (!input.next().equals("2")) {
            System.out.println("Incorrect. Please, try again.");
        }
        System.out.println("Correct! Congratulations!");
        System.out.println("Goodbye, have a nice day!");
    }
}
