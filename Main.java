package smartCanteenSystem;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== SMART CANTEEN SYSTEM ===");
            System.out.println("1. Customer Login");
            System.out.println("2. Customer Registration");
            System.out.println("3. Staff Login");
            System.out.println("4. Exit");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1 -> {
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Password: ");
                    String password = sc.nextLine();
                    int userId = UserDAO.login(email, password);
                    if (userId != -1)
                        customerMenu(sc, userId);
                    else
                        System.out.println("Invalid login!");
                }

                case 2 -> {
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Password: ");
                    String password = sc.nextLine();
                    UserDAO.register(name, email, password);
                }

                case 3 -> {
                    System.out.print("Username: ");
                    String user = sc.nextLine();
                    System.out.print("Password: ");
                    String pass = sc.nextLine();
                    if (StaffDAO.login(user, pass))
                        staffMenu(sc);
                    else
                        System.out.println("Invalid staff login!");
                }
            }

        } while (choice != 4);
        System.out.println("Thank you.\nHava a nice meal.");

        sc.close();
    }

    private static void customerMenu(Scanner sc, int userId) {
        int choice;
        do {
            System.out.println("\n--- CUSTOMER MENU ---");
            System.out.println("1. View Menu");
            System.out.println("2. Place Order");
            System.out.println("3. View My Orders");
            System.out.println("4. Logout");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> FoodDAO.viewMenu();
                case 2 -> {
                    System.out.print("Food ID: ");
                    int foodId = sc.nextInt();
                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();
                    OrderDAO.placeOrder(userId, foodId, qty);
                }
                case 3 -> OrderDAO.viewMyOrders(userId);
            }
        } while (choice != 4);
    }

    private static void staffMenu(Scanner sc) {
        int choice;
        do {
            System.out.println("\n--- STAFF MENU ---");
            System.out.println("1. Add Food");
            System.out.println("2. Update Price");
            System.out.println("3. Delete Food");
            System.out.println("4. View All Orders");
            System.out.println("5. Logout");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    sc.nextLine();
                    System.out.print("Food Name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    FoodDAO.addFood(name, price);
                }
                case 2 -> {
                    System.out.print("Food ID: ");
                    int id = sc.nextInt();
                    System.out.print("New Price: ");
                    double price = sc.nextDouble();
                    FoodDAO.updatePrice(id, price);
                }
                case 3 -> {
                    System.out.print("Food ID: ");
                    int id = sc.nextInt();
                    FoodDAO.deleteFood(id);
                }
                case 4 -> OrderDAO.viewAllOrders();
            }
        } while (choice != 5);

	}

}
