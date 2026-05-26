package Assignments;

public class Product {
    int productId;
    double price;

    Product(int productId, double price){
        this.productId = productId;
        this.price = price;
    }

    @Override
    protected void finalize() {
        System.out.println("Object " + productId + " removed");
    }

    static void main(String[] args) {
        Product product1 = new Product(1,253.65);
        Product product2 = new Product(2,458.94);
        Product product3 = new Product(3,784.69);
        product1 = null;
        product2 = null;
        product3 = null;
        System.gc();
    }
}
