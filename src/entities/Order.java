package entities;
import entities.enuns.OrderStatus;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private static DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    private Integer id;
    private LocalDateTime moment;

    private Client client;
    private OrderStatus status;
    private List<OrderItem> items = new ArrayList<>();


    public Order() {
    }

    public Order(Integer id, LocalDateTime moment, OrderStatus status, Client client) {
        this.id = id;
        this.moment = moment;
        this.status = status;
        this.client = client;
    }

    public Integer getId() {
        return id;
    }


    public LocalDateTime getMoment() {
        return moment;
    }

    public void setMoment(LocalDateTime moment) {
        this.moment = moment;
    }
    public String getMomentFormatted(){
        return df.format(moment);
    }


    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public Client getClient() {
        return client;
    }
    public List<OrderItem> getOrderItemList(){
        return items;
    }
    public void addItem(OrderItem orderItem){
        items.add(orderItem);
    }
    public void removeItem(OrderItem orderItem){
        items.remove(orderItem);
    }

    public double total(){
        double sum = 0;

        for (OrderItem o: items){
            double totalItem = o.subTotal();
            sum+= totalItem;
        }

        return sum;
    }


    public String toString(){
        return "Order ID: "
                + id
                + " | Moment: "
                + getMomentFormatted()
                + " | Status: "
                + status;
    }

}
