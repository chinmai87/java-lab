class Store {
    private static String storeName = "MegaMart Electronics";

    static class Product {
        private int productId;
        private String productName;
        private double price;

        public Product(int productId, String productName, double price) {
            this.productId = productId;
            this.productName = productName;
            this.price = price;
        }

        public void displayProductDetails() {
            System.out.println("--- Product Details ---");
            System.out.println("Product ID: " + productId);
            System.out.println("Product Name: " + productName);
            System.out.println("Price: INR " + price);
            System.out.println("Available at: " + storeName);
        }
    }
}

public class prg8 {
    public static void main(String[] args) {
        Store.Product prd = new Store.Product(101, "Wireless Headphones", 4999.00);

        prd.displayProductDetails();    }
}