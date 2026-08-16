import java.util.ArrayList;
public class TradingPlatform {
    private ArrayList<Stock> market;
    public TradingPlatform() {
        market = new ArrayList<>();
        market.add(new Stock("AAPL", "Apple", 220.50));
        market.add(new Stock("GOOGL", "Google", 180.25));
        market.add(new Stock("MSFT", "Microsoft", 510.75));
        market.add(new Stock("AMZN", "Amazon", 230.40));
        market.add(new Stock("TSLA", "Tesla", 340.60));
    }
    public ArrayList<Stock> getMarket() {
        return market;
    }
    public void displayMarket() {
        System.out.println("\n========== MARKET DATA ==========");
        System.out.printf(
            "%-10s %-20s %-10s%n",
            "Symbol",
            "Company",
            "Price"
        );
        System.out.println("------------------------------------------");
        for (Stock stock : market) {
            stock.displayStock();
        }
    }
    public Stock findStock(String symbol) {
        for (Stock stock : market) {
            if (stock.getSymbol().equalsIgnoreCase(symbol)) {
                return stock;
            }
        }
        return null;
    }
}