package idlegame;

public class NumberFormatter {
    private static String formattedNumber;

    public static String formatNumber(double number) {
        if (number >= 1e36) {
            formattedNumber = String.format("%.2e", number).replace("+", "");
        } else if (number >= 1e33) {
            formattedNumber = String.format("%.2fDc", number / 1e33);
        } else if (number >= 1e30) {
            formattedNumber = String.format("%.2fNo", number / 1e30);
        } else if (number >= 1e27) {
            formattedNumber = String.format("%.2fOc", number / 1e27);
        } else if (number >= 1e24) {
            formattedNumber = String.format("%.2fSp", number / 1e24);
        } else if (number >= 1e21) {
            formattedNumber = String.format("%.2fSx", number / 1e21);
        } else if (number >= 1e18) {
            formattedNumber = String.format("%.2fQi", number / 1e18);
        } else if (number >= 1e15) {
            formattedNumber = String.format("%.2fQa", number / 1e15);
        } else if (number >= 1e12) {
            formattedNumber = String.format("%.2fT", number / 1e12);
        } else if (number >= 1e9) {
            formattedNumber = String.format("%.2fB", number / 1e9);
        } else if (number >= 1e6) {
            formattedNumber = String.format("%.2fM", number / 1e6);
        } else if (number >= 1e3) {
            formattedNumber = String.format("%.2fK", number/1e3);
        } else if (number == (int) number) {
            formattedNumber = String.format("%.0f", number);
        } else {
            formattedNumber = String.format("%.2f", number);
        }
        return formattedNumber;
    }

}
