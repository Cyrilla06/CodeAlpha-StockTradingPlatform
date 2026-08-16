public class User {
    private String name;
    private double cash;
    public User(String name, double cash) {
        this.name = name;
        this.cash = cash;
    }
    public String getName() {
        return name;
    }
    public double getCash() {
        return cash;
    }
    public void addCash(double amount) {
        cash += amount;
    }
    public boolean deductCash(double amount) {
        if (amount <= cash) {
            cash -= amount;
            return true;
        }
         return false;
    }
    public void displayUser() {
        System.out.printf("User: %s%n", name);
        System.out.printf("Available Cash: Rs. %.2f%n", cash);
    }
}