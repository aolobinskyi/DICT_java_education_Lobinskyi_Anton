package CreditCalculator;

public class CreditCalculator {

    public int calculateMonths(int principal, int payment) {

        return (int) Math.ceil((double) principal / payment);
    }

    public void calculatePayment(int principal, int months) {

        int payment = (int) Math.ceil((double) principal / months);

        int lastPayment = principal - (months - 1) * payment;

        if (payment == lastPayment) {

            System.out.println("Your monthly payment = " + payment);

        } else {

            System.out.println("Your monthly payment = " + payment + " and the last payment = " + lastPayment + ".");
        }
    }
}
