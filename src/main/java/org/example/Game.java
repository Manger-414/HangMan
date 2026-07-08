package org.example;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Game {
    private Word word;
    private HangMan hangMan;
    private Scanner scanner;
    private Set<String> checkedSymbols;

    public Game() {
        this.word = new Word();
        this.hangMan = new HangMan();
        this.scanner = new Scanner(System.in);
        this.checkedSymbols = new HashSet<>();
    }

    public void start() {
        while (hangMan.getCurrentState() < 9 && word.isWordDontFind()) {
            System.out.println(hangMan.getCurrentStateImage());
            System.out.println(word.getCurrentWordImage());
            System.out.println("Введите символ: ");
            String answer = scanner.nextLine();

            if (answer.toLowerCase().equals("выйти")){
                break;
            }

            while (answer.length() > 1) {
                System.out.println("Вы ввели больше одного символа! Введите еще раз!");
                answer = scanner.nextLine();
            }

            while(Character.isDigit(answer.charAt(0))){
                System.out.println("Вы ввели цифру! Введите еще раз!");
                answer = scanner.nextLine();
            }

            while (!checkedSymbols.isEmpty() && checkedSymbols.contains(answer)){
                System.out.println("Вы уже вводили этот символ! Введите еще раз!");
                answer = scanner.nextLine();
            }

            checkedSymbols.add(answer);

            if (!word.checkAndChange(answer)) {
                hangMan.increaseCurrentState();
            }
        }


        System.out.println("Загаданное слово: " + word.getWord());

        System.out.println("Игра окончена, хотите сырать еще раз? (Да/Нет)");
        String answer = scanner.nextLine();

        if (answer.equalsIgnoreCase("да")){
            this.word = new Word();
            this.hangMan = new HangMan();
            this.checkedSymbols = new HashSet<>();
            start();
        }

        scanner.close();
    }
}
