public class ElectronicProduct extends Product{
    protected int warrantyMonths;

    public ElectronicProduct(String id, String name, double price, int warrantyMonths) {
        super(id, name, price);
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    double calculateFinalPrice() {
        if(warrantyMonths > 12) return price + 1000000;
        else return price;
    }

    @Override
    public void displayInfo() {
        System.out.println("ID: " + id + " | Name: " + name + " | Price: " + price + " | Bảo hành: " + warrantyMonths + " tháng");
    }
}
