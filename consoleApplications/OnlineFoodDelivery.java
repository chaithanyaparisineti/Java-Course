package consoleApplications;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Order {

    private int orderId;
    private String customerName;
    private String restaurantName;
    private double amount;
    private String status;

    public Order(int orderId, String customerName,
                 String restaurantName, double amount,
                 String status) {

        this.orderId = orderId;
        this.customerName = customerName;
        this.restaurantName = restaurantName;
        this.amount = amount;
        this.status = status;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", customerName='" + customerName + '\'' +
                ", restaurantName='" + restaurantName + '\'' +
                ", amount=" + amount +
                ", status='" + status + '\'' +
                '}';
    }
}

public class OnlineFoodDelivery {

    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(

            new Order(101, "Rahul", "Dominos", 650, "DELIVERED"),
            new Order(102, "Ravi", "KFC", 450, "CANCELLED"),
            new Order(103, "Rahul", "Dominos", 800, "DELIVERED"),
            new Order(104, "Priya", "McDonalds", 300, "PENDING"),
            new Order(105, "Ravi", "KFC", 750, "DELIVERED"),
            new Order(106, "Rahul", "Dominos", 550, "DELIVERED"),
            new Order(107, "Priya", "McDonalds", 900, "CANCELLED"),
            new Order(108, "Arun", "KFC", 600, "DELIVERED"),
            new Order(109, "Arun", "Dominos", 400, "PENDING"),
            new Order(110, "Rahul", "KFC", 1000, "DELIVERED")
        );

        // 1. Retrieve all delivered orders
        System.out.println("\n1. Delivered Orders:");

        orders.stream()
              .filter(o -> o.getStatus().equals("DELIVERED"))
              .forEach(System.out::println);


        // 2. Find cancelled orders
        System.out.println("\n2. Cancelled Orders:");

        orders.stream()
              .filter(o -> o.getStatus().equals("CANCELLED"))
              .forEach(System.out::println);


        // 3. Find orders with amount greater than 500
        System.out.println("\n3. Orders Greater Than 500:");

        orders.stream()
              .filter(o -> o.getAmount() > 500)
              .forEach(System.out::println);


        // 4. Find highest-value order
        System.out.println("\n4. Highest Value Order:");

        orders.stream()
              .max(Comparator.comparingDouble(Order::getAmount))
              .ifPresent(System.out::println);


        // 5. Calculate total revenue from delivered orders
        System.out.println("\n5. Total Delivered Revenue:");

        double revenue = orders.stream()
                .filter(o -> o.getStatus().equals("DELIVERED"))
                .mapToDouble(Order::getAmount)
                .sum();

        System.out.println(revenue);


        // 6. Group orders by restaurant
        System.out.println("\n6. Orders Grouped By Restaurant:");

        Map<String, List<Order>> groupedOrders =
                orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getRestaurantName));

        groupedOrders.forEach((restaurant, list) -> {
            System.out.println(restaurant + " : " + list);
        });


        // 7. Count orders by status
        System.out.println("\n7. Order Count By Status:");

        Map<String, Long> statusCount =
                orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getStatus,
                        Collectors.counting()));

        System.out.println(statusCount);


        // 8. Find restaurant with highest number of orders
        System.out.println("\n8. Restaurant With Highest Orders:");

        groupedOrders.entrySet().stream()
                .max(Comparator.comparingInt(
                        entry -> entry.getValue().size()))
                .ifPresent(System.out::println);


        // 9. Calculate average order value
        System.out.println("\n9. Average Order Value:");

        double average = orders.stream()
                .mapToDouble(Order::getAmount)
                .average()
                .orElse(0.0);

        System.out.println(average);


        // 10. Find customers who placed more than two orders
        System.out.println("\n10. Customers With More Than Two Orders:");

        Map<String, Long> customerCount =
                orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getCustomerName,
                        Collectors.counting()));

        customerCount.entrySet().stream()
                .filter(entry -> entry.getValue() > 2)
                .forEach(System.out::println);
    }
}
