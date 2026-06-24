public class Stock {

    private String name;
    private double price;

    // Constructor
    public Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Get stock name
    public String getName() {
        return name;
    }

    // Get stock price
    public double getPrice() {
        return price;
    }

    // Set new price (for market changes later)
    public void setPrice(double price) {
        this.price = price;
    }
}