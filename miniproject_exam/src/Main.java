public class Main {
    public static void main(String[] args) {
        ProductRepository productRepository = new ProductRepository();
        productRepository.add(new ElectronicProduct("e01", "Tủ lạnh", 1200000, 2));
        productRepository.add(new ElectronicProduct("e02", "Máy giặt", 10000000, 12));

        productRepository.add(new FoodProduct("f01", "Thịt hộp", 60000, 20));
        productRepository.add(new FoodProduct("f02", "Sữa chua", 40000, 10));

        for(Product p : productRepository) {
            if(p != null) p.displayInfo();
        }
        Product found = productRepository.findById("e01");
    }
}