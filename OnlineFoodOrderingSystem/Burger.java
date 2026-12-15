public class Burger extends FoodItem {
    private boolean isVeg;

    public Burger(int id, String name, double price, boolean isVeg) {
        super(id, name, price);
        this.isVeg = isVeg;
    }

    @Override
    public void displayDetails() {
        System.out.println(getId() + ". " + getName()
                + " (Burger - " + (isVeg ? "Veg" : "Non-Veg")
                + ") - Rs." + getPrice());
    }
}
