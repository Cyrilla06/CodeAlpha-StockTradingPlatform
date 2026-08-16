public class Transaction {
    private String type;
    private Stock stock;
    private int quantity;
    private double price;
    public Transaction(String type, Stock stock, int quantity, double price) {
        this.type = type;
        this.stock = stock;
        this.quantity = quantity;
        this.price = price;
    }
    public String getType() {
        return type;
    }
    public Stock getStock() {
        return stock;
    }
    public int getQuantity() {
        return quantity;
    }
    public double getPrice() {
        return price;
    }
    public double getTotalAmount() {
        return quantity * price;
    }
    public void displayTransaction() {
        System.out.printf(
            "%-8s %-10s %-10d Rs. %.2f%n",
            type,
            stock.getSymbol(),
            quantity,
            getTotalAmount()
        );
    }
}