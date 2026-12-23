public class Main {
    public static double celsiusVersFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }

    public static double fahrenheitVersCelsius(double fahrenheit) {
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

    public static double kmVersMiles(double km) {
        return km * 0.621371;
    }

    public static double milesVersKm(double miles) {
        return miles / 0.621371;
    }

    public static void main(String[] args) {
        System.out.println("=== Convertisseur d'unites ===");
        System.out.println("20 C = " + celsiusVersFahrenheit(20) + " F");
        System.out.println("68 F = " + fahrenheitVersCelsius(68) + " C");
        System.out.println("10 km = " + kmVersMiles(10) + " miles");
        System.out.println("6.21371 miles = " + milesVersKm(6.21371) + " km");
    }
}
