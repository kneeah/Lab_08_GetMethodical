public class CtoFTableDisplay {
    public static void main(String[] args) {
        System.out.println("Celsius to Fahrenheit Conversion Table");
        System.out.println("=======================================");
        System.out.printf("%-10s %s\n", "Celsius", "Fahrenheit");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        for(int celsius = -100; celsius <= 100; celsius++) {
            double fahrenheit = CtoF(celsius);
            System.out.printf("%-10d %.2f\n", celsius, fahrenheit);
        }

        System.out.println("=======================================");
    }
    public static double CtoF(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }
}