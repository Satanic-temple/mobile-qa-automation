package Pojo.API;

public class Product {

    private String productId;
    private int completed;
    private String upc;

    public Product(String productId, int completed, String upc) {
        this.productId = productId;
        this.completed = completed;
        this.upc = upc;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public int getCompleted() {
        return completed;
    }

    public void setCompleted(int completed) {
        this.completed = completed;
    }

    public String getUpc() {
        return upc;
    }

    public void setUpc(String upc) {
        this.upc = upc;
    }


}