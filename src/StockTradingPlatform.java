
import java.util.ArrayList;
import java.util.Scanner;

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Stock> stocks = new ArrayList<>();
        ArrayList<Transaction> transactions = new ArrayList<>();

        stocks.add(new Stock("Tata Consultancy", "TCS", 3500));
        stocks.add(new Stock("Infosys", "INFY", 1800));
        stocks.add(new Stock("Wipro", "WIPRO", 500));
        stocks.add(new Stock("HCL Technologies", "HCL", 1500));

        User user = new User("Student", 10000);

        int choice;

        System.out.println("==================================");
        System.out.println("      STOCK TRADING PLATFORM");
        System.out.println("==================================");

        do {

            System.out.println("\n1. View Market Data");
            System.out.println("2. Buy Stocks");
            System.out.println("3. Sell Stocks");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Transactions");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Stocks:");
                    System.out.printf("%-20s %-10s %s%n",
                            "Company", "Symbol", "Price");

                    for (Stock stock : stocks) {
                        stock.displayStock();
                    }
                    break;

                case 2:
                    System.out.println("\nAvailable Stocks:");

                    for (int i = 0; i < stocks.size(); i++) {
                        System.out.println((i + 1) + ". "
                                + stocks.get(i).getSymbol()
                                + " - Rs. "
                                + stocks.get(i).getPrice());
                    }

                    System.out.print("Select stock number: ");
                    int buyChoice = sc.nextInt();

                    if (buyChoice < 1 || buyChoice > stocks.size()) {
                        System.out.println("Invalid stock selection!");
                        break;
                    }

                    System.out.print("Enter quantity: ");
                    int buyQuantity = sc.nextInt();

                    Stock buyStock = stocks.get(buyChoice - 1);

                    if (user.buyStock(buyStock, buyQuantity)) {
                        transactions.add(new Transaction(
                                "BUY",
                                buyStock.getSymbol(),
                                buyQuantity,
                                buyStock.getPrice()));

                        System.out.println("Stock purchased successfully!");
                    } else {
                        System.out.println("Purchase failed! Check balance or quantity.");
                    }
                    break;

                case 3:
                    System.out.println("\nAvailable Stocks:");

                    for (int i = 0; i < stocks.size(); i++) {
                        System.out.println((i + 1) + ". "
                                + stocks.get(i).getSymbol());
                    }

                    System.out.print("Select stock number: ");
                    int sellChoice = sc.nextInt();

                    if (sellChoice < 1 || sellChoice > stocks.size()) {
                        System.out.println("Invalid stock selection!");
                        break;
                    }

                    System.out.print("Enter quantity: ");
                    int sellQuantity = sc.nextInt();

                    Stock sellStock = stocks.get(sellChoice - 1);

                    if (user.sellStock(sellStock, sellQuantity)) {
                        transactions.add(new Transaction(
                                "SELL",
                                sellStock.getSymbol(),
                                sellQuantity,
                                sellStock.getPrice()));

                        System.out.println("Stock sold successfully!");
                    } else {
                        System.out.println("Sale failed! You do not own enough shares.");
                    }
                    break;

                case 4:
                    user.displayPortfolio();

                    double portfolioValue = 0;

                    for (Stock stock : stocks) {
                        portfolioValue += stock.getPrice()
                                * getOwnedQuantity(user, stock);
                    }

                    System.out.printf("Portfolio Market Value: Rs. %.2f%n",
                            portfolioValue);

                    System.out.printf("Total Account Value: Rs. %.2f%n",
                            user.getBalance() + portfolioValue);
                    break;

                case 5:
                    System.out.println("\nTransaction History:");

                    if (transactions.isEmpty()) {
                        System.out.println("No transactions yet.");
                    } else {
                        System.out.printf("%-10s %-10s %-10s %s%n",
                                "Type", "Symbol", "Quantity", "Total");

                        for (Transaction t : transactions) {
                            t.displayTransaction();
                        }
                    }
                    break;

                case 6:
                    System.out.println("Thank you for using Stock Trading Platform!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }

    public static int getOwnedQuantity(User user, Stock stock) {
        return user.getOwnedQuantity(stock.getSymbol());
    }
}

