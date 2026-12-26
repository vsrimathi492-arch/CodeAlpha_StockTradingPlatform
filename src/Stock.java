   public class Stock {

    private String stockName;
    private String symbol;
    private double price;

    public Stock(String stockName, String symbol, double price) {
        this.stockName = stockName;
        this.symbol = symbol;
        this.price = price;
    }

    public String getStockName() {
        return stockName;
    }

    public String getSymbol() {
        return symbol;
    }

    public double getPrice() {
        return price;
    }

    public void displayStock() {
        System.out.printf("%-15s %-10s Rs. %.2f%n",
                stockName, symbol, price);
    }
}
 
