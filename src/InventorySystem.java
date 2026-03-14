import java.util.ArrayList;
import java.util.Scanner;

public class InventorySystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // here we identfi array list to store the products in the inventory
        ArrayList<Product> products = new ArrayList<>();

        int choice;
        int nextId = 1;

        do {

            // User menu ( add - show - delete - exit )
            System.out.println("1 Add Electronics");
            System.out.println("2 Add Grocery");
            System.out.println("3 Show Products");
            System.out.println("4 Delete Product");
            System.out.println("0 Exit");

            choice = readInt(input);

            // first creat the first class objcts "electronics"
            if (choice == 1) {

                System.out.print("Name: ");
                String name = readText(input);

                System.out.print("Quantity: ");
                int quantity = readInt(input);

                System.out.print("Price: ");
                double price = readDouble(input);

                System.out.print("Brand: ");
                String brand = readText(input);

                Electronics e = new Electronics(nextId, name, quantity, price, brand);
                products.add(e);
                nextId++;
                System.out.println("Product added.");
            }

            // creating the grocery objects
            else if (choice == 2) {

                System.out.print("Name: ");
                String name = readText(input);

                System.out.print("Quantity: ");
                int quantity = readInt(input);

                System.out.print("Price: ");
                double price = readDouble(input);

                System.out.print("Expiry Date: ");
                String expiry = readText(input);

                Grocery g = new Grocery(nextId, name, quantity, price, expiry);
                products.add(g);
                nextId++;
                System.out.println("Product added.");
            }

            // polymorphism Loops all the products to Call the product displayInfo().
            else if (choice == 3) {

                if (products.isEmpty()) {
                    System.out.println("No products found.");
                } else {
                    for (Product p : products) {
                        p.displayInfo();
                    }
                }
            }

            // this is for deleting product by id
            else if (choice == 4) {

                if (products.isEmpty()) {
                    System.out.println("No products to delete.");
                } else {
                    System.out.print("Enter product id to delete: ");
                    int deleteId = readInt(input);

                    boolean found = false;

                    for (int i = 0; i < products.size(); i++) {
                        if (products.get(i).getId() == deleteId) {
                            products.remove(i);
                            System.out.println("Product deleted.");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Product not found.");
                    }
                }
            }

            else if (choice != 0) {
                System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    // this method to read integer numbers only ( to avoid any Exception errors)
    public static int readInt(Scanner input) {
        while (!input.hasNextInt()) {
            System.out.println("Enter numbers only.");
            input.next();
        }
        return input.nextInt();
    }

    // and this method will read the decimal numbers only
    public static double readDouble(Scanner input) {
        while (!input.hasNextDouble()) {
            System.out.println("Enter numbers only.");
            input.next();
        }
        return input.nextDouble();
    }

    // this method read text only
    public static String readText(Scanner input) {
        while (!input.hasNext("[a-zA-Z]+")) {
            System.out.println("Enter text only.");
            input.next();
        }
        return input.next();
    }
}