import java.util.ArrayList;

public class User {

    private String name;
    private double balance;

    // Each item now stores stock + quantity
    private ArrayList<Stock> stocks;
    private ArrayList<Integer> quantities;
    private ArrayList<Transaction> transactions;

    public User(String name, double balance) {
        this.name = name;
        this.balance = balance;
        this.stocks = new ArrayList<>();
        this.quantities = new ArrayList<>();
        this.transactions = new ArrayList<>();
    }

    public double getBalance() {
        return balance;
    }

    public void buyStock(Stock stock, int qty) {

        double cost = stock.getPrice() * qty;

        if (balance >= cost) {

            balance -= cost;

            stocks.add(stock);
            quantities.add(qty);

            transactions.add(new Transaction("BUY", stock.getName(), qty, stock.getPrice()));

            System.out.println("Bought " + qty + " shares of " + stock.getName());

        } else {
            System.out.println("Not enough money!");
        }
    }

    public void sellStock(Stock stock, int qty) {

        int index = stocks.indexOf(stock);

        if (index != -1 && quantities.get(index) >= qty) {

            quantities.set(index, quantities.get(index) - qty);

            balance += stock.getPrice() * qty;

            transactions.add(new Transaction("SELL", stock.getName(), qty, stock.getPrice()));

            System.out.println("Sold " + qty + " shares of " + stock.getName());

        } else {
            System.out.println("You don't own enough of this stock!");
        }
    }

    public void showPortfolio() {

        System.out.println("\n--- PORTFOLIO ---");

        for (int i = 0; i < stocks.size(); i++) {
            System.out.println(stocks.get(i).getName() +
                    " | Qty: " + quantities.get(i) +
                    " | Price: $" + stocks.get(i).getPrice());
        }

        System.out.println("Balance: $" + balance);
    }

    public void showTransactions() {

        System.out.println("\n--- TRANSACTIONS ---");

        for (Transaction t : transactions) {
            t.display();
        }
    }
}