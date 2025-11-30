package org.bank;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Context context = new Context();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Strategy Pattern Demo");

        while (true) {
            System.out.println();
            System.out.println("Choose strategy (1,2,3) or 0 to use default and exit:");
            System.out.println("1 - Strategy 1");
            System.out.println("2 - Strategy 2");
            System.out.println("3 - Strategy 3");
            System.out.println("0 - Default / Exit");
            System.out.print("Your choice: ");
            String input = scanner.nextLine().trim();

            if (input.equals("0")) {
                context.setStrategy(null); // resets to default
                context.executeStrategy();
                break;
            }

            switch (input) {
                case "1":
                    context.setStrategy(new StrategyImpl1());
                    break;
                case "2":
                    context.setStrategy(new StrategyImpl2());
                    break;
                case "3":
                    context.setStrategy(new StrategyImpl3());
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
                    continue;
            }

            System.out.println("Creation d'un nouvel objet de " + context.getStrategy().getName());
            context.executeStrategy();
        }

        scanner.close();
        System.out.println("Exiting demo.");
    }
}