package Shop;

import java.util.Scanner;

public class Shop {
    public void welcome(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Type your name:");
        String name = sc.nextLine();
        System.out.println("Type your last name:");
        String lname = sc.nextLine();
        System.out.println("Hello "+name+" "+lname);
    }

}
