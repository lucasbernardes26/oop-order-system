package entities;

public class OrderItem {
    private Integer quantity;
    private Double price;

    private Product product;

    public OrderItem() {
    }

    public OrderItem(Integer quantity, Double price, Product product) {
        this.quantity = quantity;
        this.price = price;
        this.product = product;
    }

    public double subTotal(){
        return quantity*price;
    }



    public Integer getQuantity() {
        return quantity;
    }

    public Double getPrice() {
        return price;
    }

    public Product getProduct() {
        return product;
    }

    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Product name: ").append(product.getName());
        sb.append(" | Quantity: ").append(quantity);
        sb.append(" | Subtotal: $ ").append(String.format("%.2f", subTotal()));

        return sb.toString();
    }
}
