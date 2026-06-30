class ProductInfo {
    static String name = "Smartphone";
}

class ProductMonitor {
    static void displayStatus() {
        System.out.println("Product Name: " + ProductInfo.name);
    }
}

public class Product {
    public static void main(String[] args) {

        ProductMonitor.displayStatus();

        ProductInfo.name = "Laptop";
        ProductMonitor.displayStatus();
    }
}