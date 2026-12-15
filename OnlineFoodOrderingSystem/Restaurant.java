public class Restaurant {
    private String name;
    private String location;
    private Menu menu;

    public Restaurant(String name, String location) {
        this.name = name;
        this.location = location;
        this.menu = new Menu();
    }

    public String getName() { return name; }
    public Menu getMenu() { return menu; }

    public void displayRestaurant() {
        System.out.println("\nRestaurant: " + name);
        System.out.println("Location: " + location);
    }
}
