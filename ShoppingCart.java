import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class ShoppingCart {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // product list using ArrayList
        ArrayList<String> products = new ArrayList<String>();
        products.add("Pen");
        products.add("Notebook");
        products.add("Pencil Box");
        products.add("Eraser");
        products.add("Ruler");

        // prices stored in HashMap
        HashMap<String, Double> prices = new HashMap<String, Double>();
        prices.put("Pen", 10.0);
        prices.put("Notebook", 50.0);
        prices.put("Pencil Box", 80.0);
        prices.put("Eraser", 5.0);
        prices.put("Ruler", 20.0);

        // cart stores item name and quantity
        HashMap<String, Integer> cart = new HashMap<String, Integer>();

        int choice;

        System.out.println("Welcome to Shopping Cart");
        System.out.println("-------------------------");

        do {
            System.out.println("\n1. Show Products");
            System.out.println("2. Add Item to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Remove Item");
            System.out.println("5. Calculate Total");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice == 1) {

                System.out.println("\nAvailable Products:");
                System.out.println("-------------------");
                for (int i = 0; i < products.size(); i++) {
                    String name = products.get(i);
                    System.out.println((i + 1) + ". " + name + " - Rs." + prices.get(name));
                }

            } else if (choice == 2) {

                System.out.println("\nAvailable Products:");
                for (int i = 0; i < products.size(); i++) {
                    String name = products.get(i);
                    System.out.println((i + 1) + ". " + name + " - Rs." + prices.get(name));
                }

                System.out.print("Enter product number: ");
                int pno = sc.nextInt();

                if (pno < 1 || pno > products.size()) {
                    System.out.println("Wrong number!");
                } else {
                    String selectedItem = products.get(pno - 1);
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();

                    if (cart.containsKey(selectedItem)) {
                        int oldQty = cart.get(selectedItem);
                        cart.put(selectedItem, oldQty + qty);
                    } else {
                        cart.put(selectedItem, qty);
                    }

                    System.out.println(selectedItem + " added to cart!");
                }

            } else if (choice == 3) {

                if (cart.isEmpty()) {
                    System.out.println("Cart is empty!");
                } else {
                    System.out.println("\nYour Cart:");
                    System.out.println("----------");
                    for (String item : cart.keySet()) {
                        int qty = cart.get(item);
                        double price = prices.get(item);
                        System.out.println(item + " x" + qty + " = Rs." + (qty * price));
                    }
                }

            } else if (choice == 4) {

                if (cart.isEmpty()) {
                    System.out.println("Cart is empty!");
                } else {
                    sc.nextLine(); // clear buffer
                    System.out.print("Enter item name to remove: ");
                    String removeItem = sc.nextLine();

                    if (cart.containsKey(removeItem)) {
                        cart.remove(removeItem);
                        System.out.println(removeItem + " removed from cart.");
                    } else {
                        System.out.println("Item not found in cart.");
                    }
                }

            } else if (choice == 5) {

                if (cart.isEmpty()) {
                    System.out.println("Cart is empty!");
                } else {
                    double total = 0;
                    for (String item : cart.keySet()) {
                        int qty = cart.get(item);
                        double price = prices.get(item);
                        total = total + (qty * price);
                    }
                    System.out.println("\nTotal Amount = Rs." + total);
                    System.out.println("Thank you for shopping!");
                }

            } else if (choice == 6) {
                System.out.println("Exiting... Goodbye!");
            } else {
                System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
