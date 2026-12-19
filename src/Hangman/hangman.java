package Hangman;

import java.util.Scanner;
import java.util.Random;
import java.util.HashSet;
import java.util.Set;

public class hangman {
    private static final String[] WORDS = {"python", "java", "javascript", "kotlin"};
    private static final Random RANDOM = new Random();

    private static String chooseWord() {
        return WORDS[RANDOM.nextInt(WORDS.length)];
    }

    public static void main(String[] args) {
        System.out.println("HANGMAN");
        Scanner input = new Scanner(System.in);
        int wins = 0;
        int losses = 0;
        while (true) {
            System.out.print("Type \"play\" to play the game, \"exit\" to quit: ");
            if (!input.hasNextLine()) return;
            String command = input.nextLine();
            if (command.equals("exit")) return;
            if (command.equals("play")) {
                if (play(input, chooseWord())) {
                    wins++;
                } else {
                    losses++;
                }
            }
        }
    }

    static boolean play(Scanner input, String word) {
        StringBuilder mask = new StringBuilder("-".repeat(word.length()));
        Set<Character> guessed = new HashSet<>();
        int attempts = 8;
        while (attempts > 0 && mask.indexOf("-") >= 0) {
            System.out.println("\n" + mask);
            System.out.print("Input a letter: ");
            if (!input.hasNextLine()) return false;
            String line = input.nextLine();
            if (line.length() != 1) {
                System.out.println("You should input a single letter");
                continue;
            }
            char letter = line.charAt(0);
            if (letter < 'a' || letter > 'z') {
                System.out.println("Please enter a lowercase English letter");
                continue;
            }
            if (!guessed.add(letter)) {
                System.out.println("You've already guessed this letter");
                continue;
            }
            if (word.indexOf(letter) < 0) {
                System.out.println("That letter doesn't appear in the word");
                attempts--;
                continue;
            }
            for (int j = 0; j < word.length(); j++) {
                if (word.charAt(j) == letter) mask.setCharAt(j, letter);
            }
        }
        if (mask.indexOf("-") < 0) {
            System.out.println("You guessed the word " + word + "!");
            System.out.println("You survived!");
            return true;
        }
        System.out.println("You lost!");
        return false;
    }
}
