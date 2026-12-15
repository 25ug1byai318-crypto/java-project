public class Beverage extends FoodItem {
    private String volume;

    public Beverage(int id, String name, double price, String volume) {
        super(id, name, price);
        this.volume = volume;
    }

    @Override
    public void displayDetails() {
        System.out.println(getId() + ". " + getName()
                + " (Beverage - " + volume + ") - Rs." + getPrice());
    }
}
