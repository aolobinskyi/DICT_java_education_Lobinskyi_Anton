package CreditCalculator;

public class CreditCalculator {

    public void calculate(String type, String principalStr, String paymentStr, String periodsStr, String interestStr) {

        if (!isValid(type, principalStr, paymentStr, periodsStr, interestStr)) {
            System.out.println("Incorrect parameters");
            return;
        }

        double i = Double.parseDouble(interestStr) / (12 * 100);

        if (type.equals("diff")) {
            calculateDiff(Double.parseDouble(principalStr), Integer.parseInt(periodsStr), i);
            return;
        }

        if (paymentStr == null) {
            double principal = Double.parseDouble(principalStr);
            int periods = Integer.parseInt(periodsStr);

            int payment = calculateAnnuityPayment(principal, periods, i);

            System.out.println("Your annuity payment = " + payment + "!");
            System.out.println("Overpayment = " + (payment * periods - (int) principal));

        } else if (principalStr == null) {

            double payment = Double.parseDouble(paymentStr);
            int periods = Integer.parseInt(periodsStr);

            int principal = calculatePrincipal(payment, periods, i);

            System.out.println("Your loan principal = " + principal + "!");
            System.out.println("Overpayment = " + ((int) payment * periods - principal));

        } else if (periodsStr == null) {

            double principal = Double.parseDouble(principalStr);
            double payment = Double.parseDouble(paymentStr);

            int months = calculatePeriods(principal, payment, i);

            printTime(months);

            System.out.println("Overpayment = " + (int) (months * payment - principal));
        }
    }

    private boolean isValid(String type, String principal, String payment, String periods, String interest) {

        if (type == null || interest == null) {
            return false;
        }

        if (!type.equals("annuity") && !type.equals("diff")) {
            return false;
        }

        int missing = 0;

        if (principal == null) missing++;
        if (payment == null) missing++;
        if (periods == null) missing++;

        if (missing != 1) {
            return false;
        }

        try {

            if (principal != null && Double.parseDouble(principal) < 0) {
                return false;
            }

            if (payment != null && Double.parseDouble(payment) < 0) {
                return false;
            }

            if (periods != null && Integer.parseInt(periods) < 0) {
                return false;
            }

            if (Double.parseDouble(interest) < 0) {
                return false;
            }

        } catch (Exception e) {
            return false;
        }

        if (type.equals("diff") && payment != null) {
            return false;
        }

        return true;
    }

    private void calculateDiff(double principal, int periods, double i) {

        double total = 0;

        for (int month = 1; month <= periods; month++) {

            double currentPayment = principal / periods + i * (principal - principal * (month - 1) / periods);

            int payment = (int) Math.ceil(currentPayment);

            total += payment;

            System.out.println("Month " + month + ": payment is " + payment);
        }

        System.out.println();
        System.out.println("Overpayment = " + (int) (total - principal));
    }

    private int calculateAnnuityPayment(double principal, int periods, double i) {

        double payment = principal * (i * Math.pow(1 + i, periods)) / (Math.pow(1 + i, periods) - 1);

        return (int) Math.ceil(payment);
    }

    private int calculatePrincipal(double payment, int periods, double i) {

        double principal = payment / ((i * Math.pow(1 + i, periods)) / (Math.pow(1 + i, periods) - 1));

        return (int) Math.floor(principal);
    }

    private int calculatePeriods(double principal, double payment, double i) {

        double months = Math.log(payment / (payment - i * principal)) / Math.log(1 + i);

        return (int) Math.ceil(months);
    }

    private void printTime(int months) {

        int years = months / 12;
        int remainingMonths = months % 12;

        String result = "It will take ";

        if (years > 0) {

            result += years + (years == 1 ? " year" : " years");

            if (remainingMonths > 0) {
                result += " and " + remainingMonths + (remainingMonths == 1 ? " month" : " months");
            }

        } else {

            result += remainingMonths + (remainingMonths == 1 ? " month" : " months");
        }

        result += " to repay this loan!";

        System.out.println(result);
    }
}
