package Shop;

import java.util.Scanner;

public class shop {
    public void welcome(){
        String shopName = "Divided Spendings";
        Scanner sc = new Scanner(System.in);
        System.out.println("Type your name:");
        String name = sc.nextLine();
        System.out.println("Type your last name:");
        String lName = sc.nextLine();
        System.out.println("Welcome in shop: "+shopName);
        System.out.println("Hello "+name+" "+lName);
    }

}
