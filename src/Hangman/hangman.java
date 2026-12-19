package Hangman;

import java.util.Scanner;
import java.util.Random;

public class hangman {
    private static final String[] WORDS = {"python", "java", "javascript", "kotlin"};
    private static final Random RANDOM = new Random();

    private static String chooseWord() {
        return WORDS[RANDOM.nextInt(WORDS.length)];
    }

    public static void main(String[] args) {
        System.out.println("HANGMAN");
        Scanner input = new Scanner(System.in);
        String word = chooseWord();
        System.out.print("Guess the word: ");
        System.out.println(word.equals(input.nextLine()) ? "You survived!" : "You lost!");
    }
}
