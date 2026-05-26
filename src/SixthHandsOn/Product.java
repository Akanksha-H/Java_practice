package SixthHandsOn;

public class Product {
    String productId;
    String productName;

    Product(String productId, String productName){
        this.productId = productId;
        this.productName = productName;
        System.out.println("This product Id is " + productId + " and name is " + productName);
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Product object distroyed");
    }

    static void main(String[] args) {
        Product product01 = new Product("45125", "Pensil");

        Product product02 = product01;
        Product product03 = product01;

        product01 = null;
        product02 = null;

        System.gc(); // product 3 still points to pensil. So pensil is reachable
        product03 = null;

        System.gc();
    }
}
