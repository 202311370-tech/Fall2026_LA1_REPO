
package lab1;

/**
 * Starter class for Lab Assignment 1 (Fall 2026).
 *
 * The program converts a temperature from Celsius to Fahrenheit.
 * Expected output for 25 C: 77.0
 */
public class Main {

    public static void main(String[] args) {
        double celsius = 25.0;
        double fahrenheit = celsiusToFahrenheit(celsius);

        System.out.println("Celsius: " + celsius);
        System.out.println("Fahrenheit: " + fahrenheit);
        System.out.println("Shaikha Alhammadi");
    }

    public static double celsiusToFahrenheit(double c) {
        return (c * 9.0 / 5.0) + 32.0;
    }
}
