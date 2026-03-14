// abstract base class for all products
abstract class Product {

    private int id;
    private String name;
    private int quantity;
    private double price;

    // the constructor to make products
    public Product(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    // we will use this for the getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    // this is an abstract method  for others  subclasses
    public abstract void displayInfo();
}