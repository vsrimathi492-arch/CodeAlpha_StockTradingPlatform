
public class Transaction {

    private String transactionType;
    private String stockSymbol;
    private int quantity;
    private double price;

    public Transaction(String transactionType,
                       String stockSymbol,
                       int quantity,
                       double price) {

        this.transactionType = transactionType;
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
        this.price = price;
    }

    public void displayTransaction() {

        System.out.printf(
            "%-10s %-10s %-10d Rs. %.2f%n",
            transactionType,
            stockSymbol,
            quantity,
            price * quantity
        );
    }
}
