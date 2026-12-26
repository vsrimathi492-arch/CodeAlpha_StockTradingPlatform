
import java.util.HashMap;
import java.util.Map;

public class User {

    private String userName;
    private double balance;
    private HashMap<String, Integer> portfolio;

    public User(String userName, double balance) {
        this.userName = userName;
        this.balance = balance;
        this.portfolio = new HashMap<>();
    }

    public String getUserName() {
        return userName;
    }

    public double getBalance() {
        return balance;
    }

    public boolean buyStock(Stock stock, int quantity) {

        double cost = stock.getPrice() * quantity;

        if (quantity <= 0 || cost > balance) {
            return false;
        }

        balance -= cost;

        portfolio.put(
            stock.getSymbol(),
            portfolio.getOrDefault(stock.getSymbol(), 0) + quantity
        );

        return true;
    }

    public boolean sellStock(Stock stock, int quantity) {

        int owned = portfolio.getOrDefault(stock.getSymbol(), 0);

        if (quantity <= 0 || quantity > owned) {
            return false;
        }

        balance += stock.getPrice() * quantity;

        int remaining = owned - quantity;

        if (remaining == 0) {
            portfolio.remove(stock.getSymbol());
        } else {
            portfolio.put(stock.getSymbol(), remaining);
        }

        return true;
    }

    public void displayPortfolio() {

        System.out.println("\nYour Portfolio:");

        if (portfolio.isEmpty()) {
            System.out.println("No stocks purchased yet.");
            return;
        }

        for (Map.Entry<String, Integer> entry : portfolio.entrySet()) {
            System.out.println(
                entry.getKey() + " - " + entry.getValue() + " shares"
            );
        }

        System.out.printf("Available Balance: Rs. %.2f%n", balance);
    }
    public int getOwnedQuantity(String symbol) {
    return portfolio.getOrDefault(symbol, 0);
}
}

