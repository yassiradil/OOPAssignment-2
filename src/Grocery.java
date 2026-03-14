class Grocery extends Product {

    // grocery specific field to know if the prodect expired or not yet
    private String expiryDate;

    // constructor
    public Grocery(int id, String name, int quantity, double price, String expiryDate) {
        super(id, name, quantity, price);
        this.expiryDate = expiryDate;
    }

    // an override method
    @Override
    public void displayInfo() {
        System.out.println("ID: " + getId());
        System.out.println("Grocery: " + getName());
        System.out.println("Expiry: " + expiryDate);
        System.out.println("Price: " + getPrice());
        System.out.println("Quantity: " + getQuantity());
        System.out.println();
    }
}