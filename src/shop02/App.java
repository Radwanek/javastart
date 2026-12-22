package shop02;

import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        App app = new App();
        app.printProducts();
    }

    Product[] createProducts(){
        Product[] products = {
                new Electronics("Computer",3999.25,"Tower PC",24),
                new Electronics("Laptop",2999.69,"Notebook",12),
                new Electronics("Phone",5999.99,"Phone",48),
                new FoodProduct("Banana",3.99,"Fruits",LocalDate.of(2026,10,4)),
                new FoodProduct("Apple",2.99,"Fruits",LocalDate.of(2026,12,5)),
                new FoodProduct("Carrot",3.99,"Vegetable",LocalDate.of(2026,10,1))
        };
        return products;
    }

    void printProducts(){
         Product[] products = createProducts();
        for (Product product : products) {
            product.getDescription();
        }
        }
    }


