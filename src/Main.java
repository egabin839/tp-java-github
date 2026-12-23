public class Main {
    public static double celsiusVersFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }

    public static double fahrenheitVersCelsius(double fahrenheit) {
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

    public static void main(String[] args) {
        System.out.println("=== Convertisseur d'unites ===");
        System.out.println("20 C = " + celsiusVersFahrenheit(20) + " F");
        System.out.println("68 F = " + fahrenheitVersCelsius(68) + " C");
    }
}
