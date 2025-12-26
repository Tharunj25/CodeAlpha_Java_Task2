import java.util.HashMap;
import java.util.Scanner;

class StockTradingPlatform {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, Integer> portfolio = new HashMap<>();

        while (true) {
            System.out.println("\n--- Stock Trading Platform ---");
            System.out.println("1. Buy Stock");
            System.out.println("2. Sell Stock");
            System.out.println("3. View Portfolio");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter stock name: ");
                    String buyStock = sc.nextLine();
                    System.out.print("Enter quantity: ");
                    int buyQty = sc.nextInt();
                    portfolio.put(buyStock,
                            portfolio.getOrDefault(buyStock, 0) + buyQty);
                    System.out.println("Stock bought successfully.");
                    break;

                case 2:
                    System.out.print("Enter stock name: ");
                    String sellStock = sc.nextLine();
                    if (portfolio.containsKey(sellStock)) {
                        System.out.print("Enter quantity to sell: ");
                        int sellQty = sc.nextInt();
                        int currentQty = portfolio.get(sellStock);

                        if (sellQty <= currentQty) {
                            portfolio.put(sellStock, currentQty - sellQty);
                            System.out.println("Stock sold successfully.");
                        } else {
                            System.out.println("Not enough stock to sell.");
                        }
                    } else {
                        System.out.println("Stock not found.");
                    }
                    break;

                case 3:
                    System.out.println("\n--- Portfolio Summary ---");
                    if (portfolio.isEmpty()) {
                        System.out.println("Portfolio is empty.");
                    } else {
                        for (String stock : portfolio.keySet()) {
                            System.out.println(stock + " : " + portfolio.get(stock));
                        }
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the platform!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}