import entities.Client;
import entities.Order;
import entities.OrderItem;
import entities.Product;
import entities.enuns.OrderStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        //Criando o cliente
        System.out.println("====== CLIENT DATA ======");
        System.out.print("Name:\n>> ");
        String name = sc.nextLine();

        System.out.print("E-mail:\n>> ");
        String email = sc.nextLine();

        System.out.print("Birth date (dd/mm/yyyy):\n>> ");
        String birthDate = sc.next();
        Client client = new Client(name, email, LocalDate.parse(birthDate,DateTimeFormatter.ofPattern("dd/MM/yyyy")));

        // Dados do pedido
        System.out.println("====== ORDER DATA ======");

        System.out.print("Order ID:\n>> ");
        int orderId = sc.nextInt();

        System.out.print("Status (pending_payment, processing, shipped, or delivered):\n>> ");
        String status = sc.next();
        status = status.toUpperCase();

        System.out.print("How many items to this order?\n>> ");
        int itemsQuantity;
        itemsQuantity = sc.nextInt();
        System.out.println();
        LocalDateTime moment = LocalDateTime.now();

        Order order = new Order(orderId, moment, OrderStatus.valueOf(status), client);

        for(int i = 0; i < itemsQuantity; i++){

            System.out.println("Enter #" + (i+1) + " data: ");
            System.out.print("Product name: ");
            String productName = sc.next();

            System.out.print("Product price: ");
            double price = sc.nextDouble();

            System.out.print("Product quantity: ");
            int quantity = sc.nextInt();

            Product product = new Product(productName, price);
            OrderItem orderItem = new OrderItem(quantity, product.getPrice(), product);
            order.addItem(orderItem);
        }

        System.out.println("\n========== ORDER SUMMARY ==========\n");
        System.out.println("Order moment: " + order.getMomentFormatted());
        System.out.println("Order status: " + order.getStatus());
        System.out.println(client);

        System.out.println("Order Items: ");
        double sum = 0;
        for (OrderItem orderItem: order.getOrderItemList()){
            System.out.println(orderItem);
            sum += orderItem.subTotal();
        }
        System.out.printf("Subtotal: $ %.2f\n", sum);

        sc.close();
    }
}
