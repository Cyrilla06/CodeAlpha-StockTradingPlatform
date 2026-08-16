import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TradingPlatform platform = new TradingPlatform();
        Portfolio portfolio = new Portfolio();
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter initial cash: Rs. ");
        double cash = sc.nextDouble();
        User user = new User(name, cash);
        int choice;
        do {
            System.out.println("\n==============================");
            System.out.println("    STOCK TRADING PLATFORM");
            System.out.println("==============================");
            System.out.println("1. Display Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Transaction History");
            System.out.println("6. View Account Balance");
            System.out.println("7. Exit");
            System.out.println("==============================");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    platform.displayMarket();
                    break;
                case 2:
                    platform.displayMarket();
                    System.out.print("\nEnter stock symbol: ");
                    String buySymbol = sc.next();
                    Stock buyStock = platform.findStock(buySymbol);
                    if (buyStock == null) {
                        System.out.println("Stock not found.");
                        break;
                    }
                    System.out.print("Enter quantity: ");
                    int buyQuantity = sc.nextInt();
                    if (buyQuantity <= 0) {
                        System.out.println("Quantity must be greater than zero.");
                        break;
                    }
                    portfolio.buyStock(
                        buyStock,
                        buyQuantity,
                        user
                    );
                    break;
                case 3:
                    platform.displayMarket();
                    System.out.print("\nEnter stock symbol: ");
                    String sellSymbol = sc.next();
                    Stock sellStock = platform.findStock(sellSymbol);
                    if (sellStock == null) {
                        System.out.println("Stock not found.");
                        break;
                    }
                    System.out.print("Enter quantity: ");
                    int sellQuantity = sc.nextInt();
                    if (sellQuantity <= 0) {
                        System.out.println("Quantity must be greater than zero.");
                        break;
                    }
                    portfolio.sellStock(
                        sellStock,
                        sellQuantity,
                        user
                    );
                    break;
                case 4:
                    ArrayList<Stock> market = platform.getMarket();
                    portfolio.displayPortfolio(market);
                    break;
                case 5:
                    portfolio.displayTransactions();
                    break;
                case 6:
                    user.displayUser();
                    break;
                case 7:
                    System.out.println("\nThank you for using the Stock Trading Platform!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                }
        } while (choice != 7);
        sc.close();
    }
}