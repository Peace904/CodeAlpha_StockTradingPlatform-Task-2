import java.util.ArrayList;
import java.util.Scanner;

public class StockMarketApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Stock> market = new ArrayList<>();
        market.add(new Stock("Apple", 150));
        market.add(new Stock("Tesla", 220));
        market.add(new Stock("Google", 280));

        System.out.print("Enter your name: ");
        String name = input.nextLine();

        User user = new User(name, 1000);

        int choice;

        do {
            System.out.println("\n===== STOCK MARKET MENU =====");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Transactions / Exit");
            System.out.println("6. Exit");

            System.out.print("Choose option: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n--- MARKET ---");
                    for (int i = 0; i < market.size(); i++) {
                        Stock s = market.get(i);
                        System.out.println(i + ". " + s.getName() + " - $" + s.getPrice());
                    }
                    break;

                case 2:
                    System.out.print("Enter stock number: ");
                    int buyIndex = input.nextInt();

                    System.out.print("Enter quantity: ");
                    int buyQty = input.nextInt();

                    if (buyIndex >= 0 && buyIndex < market.size()) {
                        user.buyStock(market.get(buyIndex), buyQty);
                    }
                    break;

                case 3:
                    System.out.print("Enter stock number: ");
                    int sellIndex = input.nextInt();

                    System.out.print("Enter quantity: ");
                    int sellQty = input.nextInt();

                    if (sellIndex >= 0 && sellIndex < market.size()) {
                        user.sellStock(market.get(sellIndex), sellQty);
                    }
                    break;

                case 4:
                    user.showPortfolio();
                    break;

                case 5:
                    user.showTransactions();
                    System.out.println("Exiting system...");
                    break;

                case 6:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option!");
            }

        } while (choice != 6);

        input.close();
    }
}