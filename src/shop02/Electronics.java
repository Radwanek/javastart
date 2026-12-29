package shop02;

public class Electronics extends Product {
    private int warranty;

    Electronics(String name, double price, String category, int warranty) {
        super(name, price, category);
        this.warranty = warranty;
    }

    @Override
    public void getDescription() {
        System.out.println("Product " + getName() + " " + getPrice() + " " + getCategory() + " " + getWarranty());
    }

    public int getWarranty() {
        return warranty;
    }
}