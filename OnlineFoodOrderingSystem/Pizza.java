public class Pizza extends FoodItem {
    private String size;

    public Pizza(int id, String name, double price, String size) {
        super(id, name, price);
        this.size = size;
    }

    @Override
    public void displayDetails() {
        System.out.println(getId() + ". " + getName()
                + " (Pizza - " + size + ") - Rs." + getPrice());
    }
}
