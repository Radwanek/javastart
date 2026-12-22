package shop;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Shop {

    private Scanner sc = new Scanner(System.in);

    public void welcome() {
        String shopName = "Divided Spendings";

        System.out.println("Type your name:");
        String name = sc.nextLine();
        System.out.println("Type your age:");
        String age = sc.nextLine();
        System.out.println("Welcome in shop: " + shopName);
        System.out.println("Hello " + name + " " + age);
    }

    private String[] products = {"Chleb", "Mleko", "Piwo", "Ser"};
    private double[] prices = {4.50, 3.20, 6.00, 12.90};

    public void printBill() {
        StringBuilder bill = new StringBuilder();
        double summary = 0;
        for (int i = 0; i < products.length; i++) {
            System.out.println("Type amount of " + products[i]);
            int amount = sc.nextInt();
            Double productPrice = Calculator.mul(prices[i], amount);
            bill.append("%s %d * %.2f = %.2f %n".formatted(products[i], amount, prices[i], productPrice));

            summary += productPrice;
        }
        System.out.println("Here's the bill");
        bill.append("Total %.2f %n".formatted(summary));
        System.out.println(bill);

    }
}


