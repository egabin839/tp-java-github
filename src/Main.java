import java.util.Locale;
import java.util.Scanner;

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
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        System.out.println("=== Convertisseur d'unites ===");
        System.out.println("1. Celsius -> Fahrenheit");
        System.out.println("2. Fahrenheit -> Celsius");
        System.out.println("3. Kilometres -> Miles");
        System.out.println("4. Miles -> Kilometres");
        System.out.print("Choisissez une option (1-4) : ");

        if (!scanner.hasNextInt()) {
            System.out.println("Erreur : veuillez entrer un numero valide.");
            scanner.close();
            return;
        }

        int choix = scanner.nextInt();
        System.out.print("Entrez la valeur a convertir : ");

        if (!scanner.hasNextDouble()) {
            System.out.println("Erreur : veuillez entrer un nombre valide.");
            scanner.close();
            return;
        }

        double valeur = scanner.nextDouble();

        switch (choix) {
            case 1:
                System.out.println("Resultat : " + celsiusVersFahrenheit(valeur) + " F");
                break;
            case 2:
                System.out.println("Resultat : " + fahrenheitVersCelsius(valeur) + " C");
                break;
            case 3:
                System.out.println("Resultat : " + kmVersMiles(valeur) + " miles");
                break;
            case 4:
                System.out.println("Resultat : " + milesVersKm(valeur) + " km");
                break;
            default:
                System.out.println("Choix invalide.");
                break;
        }

        scanner.close();
    }
}
