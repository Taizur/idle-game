package idlegame;

public class NumberFormatTester {
    private static double testNotation = 10000000000000000000000000000000000000.0;
    private static double testDc = 1e33;
    private static double testNo = 1e30;
    private static double testOc = 1e27;
    private static double testSp = 1e24;
    private static double testSx = 1e21;
    private static double testQi = 1e18;
    private static double testQa = 1e15;
    private static double testT = 1e12;
    private static double testB = 1e9;
    private static double testM = 1e6;
    private static double testK = 1e3;
    private static double testNormal = 765.8770986098;


    public static void main(String[] args) {
        System.out.println("Notation test result: " + NumberFormatter.formatNumber(testNotation));
        System.out.println("Dc test result: " + NumberFormatter.formatNumber(testDc));
        System.out.println("No test result: " + NumberFormatter.formatNumber(testNo));
        System.out.println("Oc test result: " + NumberFormatter.formatNumber(testOc));
        System.out.println("Sp test result: " + NumberFormatter.formatNumber(testSp));
        System.out.println("Sx test result: " + NumberFormatter.formatNumber(testSx));
        System.out.println("Qi test result: " + NumberFormatter.formatNumber(testQi));
        System.out.println("Qa test result: " + NumberFormatter.formatNumber(testQa));
        System.out.println("T test result: " + NumberFormatter.formatNumber(testT));
        System.out.println("B test result: " + NumberFormatter.formatNumber(testB));
        System.out.println("M test result: " + NumberFormatter.formatNumber(testM));
        System.out.println("K test result: " + NumberFormatter.formatNumber(testK));
        System.out.println("Normal test result: " + NumberFormatter.formatNumber(testNormal));
    }
}
