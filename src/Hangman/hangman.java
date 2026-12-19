package Hangman;

import java.util.Scanner;

public class hangman {
    public static void main(String[] args) {
        System.out.println("HANGMAN");
        Scanner input = new Scanner(System.in);
        String word = "java";
        System.out.print("Guess the word: ");
        System.out.println(word.equals(input.nextLine()) ? "You survived!" : "You lost!");
    }
}
