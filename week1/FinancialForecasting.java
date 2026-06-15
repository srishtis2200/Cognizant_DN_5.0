package week1;

public class FinancialForecasting {

    // calculates year-wise projection
    static double[] calculateProjection(double principal, double growthPercent, int n) {

        double[] trend = new double[n + 1];

        trend[0] = principal;

        for (int yearIndex = 1; yearIndex <= n; yearIndex++) {
            double previous = trend[yearIndex - 1];
            trend[yearIndex] = previous + (previous * growthPercent);
        }

        return trend;
    }

    public static void main(String[] args) {

        double principalAmount = 15000;
        double yearlyRate = 0.08;
        int totalYears = 6;

        System.out.println("Financial Forecast Simulation\n");

        double[] projection = calculateProjection(principalAmount, yearlyRate, totalYears);

        for (int i = 0; i < projection.length; i++) {
            System.out.println("After Year " + i + " : " + projection[i]);
        }

        System.out.println("\nForecast completed using iterative DP model.");
    }
}