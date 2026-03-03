public class FoodProduct extends Product {
    protected int discountPercent;

    public FoodProduct(String id, String name, double price, int discountPercent) {
        super(id, name, price);
        this.discountPercent = discountPercent;
    }

    @Override
    double calculateFinalPrice() {
        return price - (price * discountPercent / 100);
    }

    @Override
    public void displayInfo() {
        System.out.println("ID: " + id + " | Name: " + name + " | Price: " + price + " | Giảm giá: " + discountPercent + "%");
    }
}
