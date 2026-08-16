import java.util.ArrayList;
import java.util.HashMap;
public class Portfolio {
    private HashMap<String, Integer> holdings;
    private ArrayList<Transaction> transactions;
    public Portfolio() {
        holdings = new HashMap<>();
        transactions = new ArrayList<>();
    }
    public boolean buyStock(Stock stock, int quantity, User user) {
        double totalCost = stock.getPrice() * quantity;
        if (!user.deductCash(totalCost)) {
            System.out.println("Insufficient cash.");
            return false;
        }
        String symbol = stock.getSymbol();
        holdings.put(
            symbol,
            holdings.getOrDefault(symbol, 0) + quantity
        );
        transactions.add(
            new Transaction("BUY", stock, quantity, stock.getPrice())
        );
        System.out.println("Stock purchased successfully.");
        return true;
    }
    public boolean sellStock(Stock stock, int quantity, User user) {
        String symbol = stock.getSymbol();
        int ownedQuantity = holdings.getOrDefault(symbol, 0);
        if (quantity > ownedQuantity) {
            System.out.println("You do not own enough shares.");
            return false;
        }
        double totalValue = stock.getPrice() * quantity;
        user.addCash(totalValue);
        int remaining = ownedQuantity - quantity;
        if (remaining == 0) {
            holdings.remove(symbol);
        } else {
            holdings.put(symbol, remaining);
        }
        transactions.add(
            new Transaction("SELL", stock, quantity, stock.getPrice())
        );
        System.out.println("Stock sold successfully.");
        return true;
    }
    public void displayPortfolio(ArrayList<Stock> market) {
        System.out.println("\n========== PORTFOLIO ==========");
        if (holdings.isEmpty()) {
            System.out.println("No stocks in portfolio.");
            return;
        }
        double totalValue = 0;
        System.out.printf(
            "%-10s %-10s %-15s%n",
            "Symbol", "Quantity", "Value"
        );
        for (Stock stock : market) {
            String symbol = stock.getSymbol();
            int quantity = holdings.getOrDefault(symbol, 0);
            if (quantity > 0) {
                double value = quantity * stock.getPrice();
                totalValue += value;
                System.out.printf(
                    "%-10s %-10d Rs. %.2f%n",
                    symbol,
                    quantity,
                    value
                );
            }
        }
        System.out.println("-------------------------------");
        System.out.printf(
            "Total Portfolio Value: Rs. %.2f%n",
            totalValue
        );
    }
    public void displayTransactions() {
        System.out.println("\n======= TRANSACTION HISTORY =======");
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        System.out.printf(
            "%-8s %-10s %-10s %-15s%n",
            "Type", "Symbol", "Quantity", "Total"
        );
        for (Transaction transaction : transactions) {
            transaction.displayTransaction();
        }
    }
}