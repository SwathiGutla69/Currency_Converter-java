import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CurrencyConverter {

    private static final Map<String, Double> exchangeRates = new HashMap<>();

    static {
        exchangeRates.put("USD", 1.0);
        exchangeRates.put("INR", 83.50);
        exchangeRates.put("EUR", 0.92);
        exchangeRates.put("GBP", 0.79);
        exchangeRates.put("JPY", 157.20);
    }

    public static double convert(String from, String to, double amount) {
        double usdAmount = amount / exchangeRates.get(from);
        return usdAmount * exchangeRates.get(to);
    }

    public static void displayCurrencies() {
        System.out.println("\nAvailable Currencies:");
        System.out.println("USD - US Dollar");
        System.out.println("INR - Indian Rupee");
        System.out.println("EUR - Euro");
        System.out.println("GBP - British Pound");
        System.out.println("JPY - Japanese Yen");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("      CURRENCY CONVERTER SYSTEM");
        System.out.println("====================================");

        boolean continueConversion = true;

        while (continueConversion) {

            displayCurrencies();

            System.out.print("\nEnter Source Currency: ");
            String fromCurrency = sc.next().toUpperCase();

            System.out.print("Enter Target Currency: ");
            String toCurrency = sc.next().toUpperCase();

            if (!exchangeRates.containsKey(fromCurrency)
                    || !exchangeRates.containsKey(toCurrency)) {

                System.out.println("Invalid Currency Code!");
                continue;
            }

            if (fromCurrency.equals(toCurrency)) {
                System.out.println("Source and Target Currency cannot be same!");
                continue;
            }

            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();

            if (amount <= 0) {
                System.out.println("Amount must be greater than zero!");
                continue;
            }

            double result = convert(fromCurrency, toCurrency, amount);

            System.out.println("\n---------- Conversion Result ----------");
            System.out.printf("%.2f %s = %.2f %s%n",
                    amount, fromCurrency, result, toCurrency);
            System.out.println("---------------------------------------");

            System.out.print("\nDo you want another conversion? (yes/no): ");
            String choice = sc.next();

            if (!choice.equalsIgnoreCase("yes")) {
                continueConversion = false;
            }
        }

        System.out.println("\nThank you for using Currency Converter!");
        sc.close();
    }
}