class Electronics extends Product {

    private String brand;

    // the constructor method
    public Electronics(int id, String name, int quantity, double price, String brand) {
        super(id, name, quantity, price);
        this.brand = brand;
    }

    // application for the override display method
    @Override
    public void displayInfo() {
        System.out.println("ID: " + getId());
        System.out.println("Electronics: " + getName());
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + getPrice());
        System.out.println("Quantity: " + getQuantity());
        System.out.println();
    }
}
