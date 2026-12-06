package CreditCalculator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String type = System.getProperty("type");
        String principal = System.getProperty("principal");
        String payment = System.getProperty("payment");
        String periods = System.getProperty("periods");
        String interest = System.getProperty("interest");

        CreditCalculator calculator = new CreditCalculator();

        calculator.calculate(type, principal, payment, periods, interest);
    }
}
