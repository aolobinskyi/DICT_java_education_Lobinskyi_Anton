package CreditCalculator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        CreditCalculator calculator = new CreditCalculator();

        System.out.println("Enter the loan principal:");
        int principal = scanner.nextInt();

        System.out.println("What do you want to calculate?");
        System.out.println("type \"m\" - for number of monthly payments,");
        System.out.println("type \"p\" - for the monthly payment:");

        String choice = scanner.next();

        if (choice.equals("m")) {

            System.out.println("Enter the monthly payment:");
            int payment = scanner.nextInt();

            int months = calculator.calculateMonths(principal, payment);

            System.out.println("It will take " + months + (months == 1 ? " month" : " months") + " to repay the loan");

        } else if (choice.equals("p")) {

            System.out.println("Enter the number of months:");
            int months = scanner.nextInt();

            calculator.calculatePayment(principal, months);
        }

        scanner.close();
    }
}
