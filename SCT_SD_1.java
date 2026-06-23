import java.util.Scanner;
public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Temperature Converter ===");
        System.out.println("1. Celsius to Fahrenheit & Kelvin");
        System.out.println("2. Fahrenheit to Celsius & Kelvin");
        System.out.println("3. Kelvin to Celsius & Fahrenheit");
        System.out.print("Choose an option (1-3): ");
        int choice = sc.nextInt();
        double temp, celsius, fahrenheit, kelvin;
        switch (choice) {
            case 1:
                System.out.print("Enter temperature in Celsius: ");
                temp = sc.nextDouble();
                fahrenheit = (temp * 9 / 5) + 32;
                kelvin = temp + 273.15;
                System.out.printf("Fahrenheit: %.2f°F%n", fahrenheit);
                System.out.printf("Kelvin: %.2f K%n", kelvin);
                break;
            case 2:
                System.out.print("Enter temperature in Fahrenheit: ");
                temp = sc.nextDouble();
                celsius = (temp - 32) * 5 / 9;
                kelvin = celsius + 273.15;
                System.out.printf("Celsius: %.2f°C%n", celsius);
                System.out.printf("Kelvin: %.2f K%n", kelvin);
                break;
            case 3:
                System.out.print("Enter temperature in Kelvin: ");
                temp = sc.nextDouble();
                celsius = temp - 273.15;
                fahrenheit = (celsius * 9 / 5) + 32;
                System.out.printf("Celsius: %.2f°C%n", celsius);
                System.out.printf("Fahrenheit: %.2f°F%n", fahrenheit);
                break;
            default:
                System.out.println("Invalid choice!");
        }
        sc.close();
    }
}