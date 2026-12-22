package shop02;

public class Electronics extends Product {
    int warranty;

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

    public void setWarranty(int warranty) {
        this.warranty = warranty;
    }
}
