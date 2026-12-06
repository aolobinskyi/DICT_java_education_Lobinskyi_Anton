package CreditCalculator;

public class CreditCalculator {

    public int calculateAnnuityPayment(double principal, int periods, double interest) {
        double i = interest / (12 * 100);

        double payment = principal * (i * Math.pow(1 + i, periods)) / (Math.pow(1 + i, periods) - 1);

        return (int) Math.ceil(payment);
    }

    public int calculatePrincipal(double payment, int periods, double interest) {

        double i = interest / (12 * 100);

        double principal = payment / ((i * Math.pow(1 + i, periods)) / (Math.pow(1 + i, periods) - 1));

        return (int) Math.floor(principal);
    }

    public int calculatePeriods(double principal, double payment, double interest) {

        double i = interest / (12 * 100);

        double result = Math.log(payment / (payment - i * principal)) / Math.log(1 + i);

        return (int) Math.ceil(result);
    }

    public void printTime(int months) {

        int years = months / 12;
        int remainingMonths = months % 12;

        String text = "It will take ";

        if (years > 0) {

            text += years + (years == 1 ? " year" : " years");

            if (remainingMonths > 0) {

                text += " and " + remainingMonths + (remainingMonths == 1 ? " month" : " months");
            }

        } else {

            text += remainingMonths + (remainingMonths == 1 ? " month" : " months");
        }

        text += " to repay this loan!";

        System.out.println(text);
    }
}
