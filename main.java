package main;

    import java.util.*;

    public class main {

        static List<Map<String, Object>> orders = new ArrayList<>();

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("\n===== Laundry System =====");
                System.out.println("1. Create Order");
                System.out.println("2. View Orders");
                System.out.println("3. Update Status");
                System.out.println("4. Dashboard");
                System.out.println("5. Exit");

                System.out.print(" Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {
                    createOrder(sc);
                } else if (choice == 2) {
                    viewOrders();
                } else if (choice == 3) {
                    updateStatus(sc);
                } else if (choice == 4) {
                    dashboard();
                } else {
                    System.out.println("Exit...");
                    break;
                }
            }
        }

        static void createOrder(Scanner sc) {
            System.out.print("Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Phone: ");
            String phone = sc.nextLine();

            System.out.print("Enter number of items: ");
            int n = sc.nextInt();
            sc.nextLine();

            double total = 0;

            for (int i = 0; i < n; i++) {
                System.out.print("Enter price: ");
                int price = sc.nextInt();

                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();
                sc.nextLine();

                total += price * qty;
            }

            Map<String, Object> order = new HashMap<>();
            order.put("name", name);
            order.put("phone", phone);
            order.put("total", total);
            order.put("status", "RECEIVED");

            orders.add(order);

            System.out.println("Order Created! Total = " + total);
        }

        static void viewOrders() {
            if (orders.isEmpty()) {
                System.out.println("No orders!");
                return;
            }

            for (Map<String, Object> o : orders) {
                System.out.println("\nName: " + o.get("name"));
                System.out.println("Phone: " + o.get("phone"));
                System.out.println("Total: " + o.get("total"));
                System.out.println("Status: " + o.get("status"));
            }
        }

        static void updateStatus(Scanner sc) {

            System.out.print("Enter phone: ");
            String phone = sc.nextLine();

            for (Map<String, Object> o : orders) {

                if (o.get("phone").equals(phone)) {

                    System.out.print("Enter new status: ");
                    String status = sc.nextLine();

                    o.put("status", status);

                    System.out.println("Status Updated!");
                    return;
                }
            }

            System.out.println(" Order not found!");
        }

        static void dashboard() {

            int totalOrders = orders.size();
            double revenue = 0;

            Map<String, Integer> statusCount = new HashMap<>();

            for (Map<String, Object> o : orders) {
                revenue += (double) o.get("total");

                String status = (String) o.get("status");
                statusCount.put(status, statusCount.getOrDefault(status, 0) + 1);
            }

            System.out.println("\n===== Dashboard =====");
            System.out.println("Total Orders: " + totalOrders);
            System.out.println("Total Revenue: " + revenue);
            System.out.println("Orders by Status: " + statusCount);
        }
    }

