import java.text.NumberFormat;
import java.util.Scanner;

public class MortgageCalculator {

    private static final int PERCENT = 100;
    private static final int MONTHS_IN_YEAR = 12;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int principal = readPrincipal(scanner);
        double annualInterest = readInterest(scanner);
        int period = readPeriod(scanner);

        double monthlyInterest = (annualInterest / PERCENT) / MONTHS_IN_YEAR;
        int payments = period * MONTHS_IN_YEAR;

        double factor = Math.pow(1 + monthlyInterest, payments);

        double mortgage =
                principal * ((monthlyInterest * factor) / (factor - 1));

        String formattedMortgage =
                NumberFormat.getCurrencyInstance().format(mortgage);

        System.out.println("Mortgage: " + formattedMortgage);

        scanner.close();
    }

    private static int readPrincipal(Scanner scanner) {
        while (true) {
            System.out.print("Principal ($1K - $1M): ");
            int principal = scanner.nextInt();
            if (principal >= 1000 && principal <= 1_000_000)
                return principal;
            System.out.println("Enter a number between 1,000 and 1,000,000");
        }
    }

    private static double readInterest(Scanner scanner) {
        while (true) {
            System.out.print("Annual Interest Rate: ");
            double interest = scanner.nextDouble();
            if (interest > 0 && interest <= 30)
                return interest;
            System.out.println("Enter a value greater than 0 and ≤ 30");
        }
    }

    private static int readPeriod(Scanner scanner) {
        while (true) {
            System.out.print("Period (Years): ");
            int period = scanner.nextInt();
            if (period >= 1 && period <= 30)
                return period;
            System.out.println("Enter a value between 1 and 30");
        }
    }
}