package CreditCalculator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        CreditCalculator calculator = new CreditCalculator();

        System.out.println("What do you want to calculate?");
        System.out.println("type \"n\" for number of monthly payments,");
        System.out.println("type \"a\" for annuity monthly payment amount,");
        System.out.println("type \"p\" for loan principal:");

        String choice = scanner.next();

        switch (choice) {

            case "n":

                System.out.println("Enter the loan principal:");
                double principal = scanner.nextDouble();

                System.out.println("Enter the monthly payment:");
                double payment = scanner.nextDouble();

                System.out.println("Enter the loan interest:");
                double interest = scanner.nextDouble();

                int months = calculator.calculatePeriods(principal, payment, interest);

                calculator.printTime(months);
                break;

            case "a":

                System.out.println("Enter the loan principal:");
                principal = scanner.nextDouble();

                System.out.println("Enter the number of periods:");
                int periods = scanner.nextInt();

                System.out.println("Enter the loan interest:");
                interest = scanner.nextDouble();

                int annuityPayment = calculator.calculateAnnuityPayment(principal, periods, interest);

                System.out.println("Your monthly payment = " + annuityPayment + "!");
                break;

            case "p":

                System.out.println("Enter the annuity payment:");
                payment = scanner.nextDouble();

                System.out.println("Enter the number of periods:");
                periods = scanner.nextInt();

                System.out.println("Enter the loan interest:");
                interest = scanner.nextDouble();

                int loanPrincipal = calculator.calculatePrincipal(payment, periods, interest);

                System.out.println("Your loan principal = " + loanPrincipal + "!");
                break;

            default:
                System.out.println("Incorrect choice!");
        }

        scanner.close();
    }
}
