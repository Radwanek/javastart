package shop02;

import java.time.LocalDate;

public class FoodProduct extends Product {
    private LocalDate expiryDate;

    public FoodProduct(String name, double price, String category, LocalDate expiryDate) {
        super(name, price, category);
        this.expiryDate = expiryDate;
    }

    @Override
    public void getDescription() {
        System.out.println("Product " + getName() + " " + getPrice() + " "
                + getCategory() + " " + getExpiryDate());
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }
}
