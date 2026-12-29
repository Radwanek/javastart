package shop;

import java.util.Scanner;

public class Shop {
    private Scanner sc = new Scanner(System.in);
    private String name;
    private int age;
    private static final double DISCOUNT = 0.1;
    String shopName = "Divided Spendings";

    public void welcome() {
        System.out.println("Type your name:");
        name = sc.nextLine();

        System.out.println("Type your age:");
        age = sc.nextInt();

        System.out.println("Welcome in shop: " + shopName);
        System.out.println("Hello " + name + " " + age);
    }

    private String[] products = {"Chleb", "Mleko", "Piwo", "Ser"};
    private double[] prices = {4.50, 3.20, 6.00, 12.90};

    public void printBill() {
        StringBuilder bill = new StringBuilder();
        double summary = 0;

        for (int i = 0; i < products.length; i++) {
            if (checkAge(i)) {
                continue;
            }
            System.out.println("Type amount of " + products[i]);
            int amount = checkAmount(i);
            double productPrice = Calculator.multiply(prices[i], amount);
            bill.append("%s %d * %.2f = %.2f %n".formatted(products[i], amount, prices[i], productPrice));
            summary = Calculator.add(summary, productPrice);

        }
        double finalPrice = checkDiscount(summary);
        System.out.println("Here's Your final bill");
        bill.append("Total %.2f %n".formatted(finalPrice));
        System.out.println(bill);
        billSplitCheck(finalPrice);
        System.out.println("Thank you");
    }

    private void billSplitCheck(double finalPrice) {
        System.out.println("Do you want to split the bill? Type yes or no");
        sc.nextLine();
        String answer = sc.nextLine();

        if (answer.equalsIgnoreCase("yes")) {
            System.out.println("For how many people?");
            int people = sc.nextInt();
            if (people <= 0) {
                System.out.println("Błąd cholero nie dziel przez zero");
            } else {
                double priceForEach = Calculator.divide(finalPrice, people);
                System.out.println("Your diveded bill for: " + people + " people, equals %.2f for each one of you".formatted(priceForEach));
            }
        }
    }

    private static double checkDiscount(double summary) {
        double finalPrice = summary;

        if (summary > 100) {
            System.out.println("Your total: " + summary + " is above 100 You will get 10% discount at the end");
            finalPrice = Calculator.substract(finalPrice, Calculator.multiply(finalPrice, DISCOUNT));
        }

        return finalPrice;
    }

    private int checkAmount(int i) {
        boolean askAgain = true;
        int amount;

        do {
            amount = sc.nextInt();
            if (amount < 0) {
                System.out.println("Please enter valid amount of product " + products[i]);
            } else {
                askAgain = false;
            }
        } while (askAgain);

        return amount;
    }

    private boolean checkAge(int i) {
        if (age < 18 && products[i].equals("Piwo")) {
            System.out.println("You are too young to buy beer");
            return true;
        } else return false;
    }
}


