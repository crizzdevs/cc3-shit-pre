import java.util.Scanner;

class Converter {

    private double kilometers;
    private double miles;
    private double celsius;
    private double fahrenheit;
    private double usDollars;
    private double philippinePesos;

    public double getKilometers() {
        return kilometers;
    }

    public void setKilometers(double kilometers) {
        this.kilometers = kilometers;
    }

    public double getMiles() {
        return miles;
    }

    public void setMiles(double miles) {
        this.miles = miles;
    }

    public double getCelsius() {
        return celsius;
    }

    public void setCelsius(double celsius) {
        this.celsius = celsius;
    }

    public double getFahrenheit() {
        return fahrenheit;
    }

    public void setFahrenheit(double fahrenheit) {
        this.fahrenheit = fahrenheit;
    }

    public double getUsDollars() {
        return usDollars;
    }

    public void setUsDollars(double usDollars) {
        this.usDollars = usDollars;
    }

    public double getPhilippinePesos() {
        return philippinePesos;
    }

    public void setPhilippinePesos(double philippinePesos) {
        this.philippinePesos = philippinePesos;
    }

    public double ConvertKilometersToMiles() {
        return kilometers * 0.621371;
    }

    public double ConvertMilesToKilometers() {
        return miles * 1.60934;
    }

    public double ConvertCelsiusToFahrenheit() {
        return (celsius * 9 / 5) + 32;
    }

    public double ConvertFahrenheitToCelsius() {
        return (fahrenheit - 32) * 5 / 9;
    }

    public double ConvertUSDollarsToPhilippinePesos() {
        return usDollars * 57.8;
    }

    public double ConvertPhilippinePesosToUSDollars() {
        return philippinePesos / 57.8;
    }
}

public class Konbirtir {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Converter converter = new Converter();
        int choice;

        do {
            System.out.println("\n Try mo mag convert pre");
            System.out.println("1. Kilometers to Miles");
            System.out.println("2. Miles to Kilometers");
            System.out.println("3. Celsius to Fahrenheit");
            System.out.println("4. Fahrenheit to Celsius");
            System.out.println("5. US Dollars to Philippine Pesos");
            System.out.println("6. Philippine Pesos to US Dollars");
            System.out.println("7. Exit");
            System.out.print("Pili kana sah: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter kilometers: ");
                    converter.setKilometers(scanner.nextDouble());
                    System.out.printf("Miles: %.2f\n", converter.ConvertKilometersToMiles());
                    break;

                case 2:
                    System.out.print("Enter miles: ");
                    converter.setMiles(scanner.nextDouble());
                    System.out.printf("Kilometers: %.2f\n", converter.ConvertMilesToKilometers());
                    break;

                case 3:
                    System.out.print("Enter Celsius: ");
                    converter.setCelsius(scanner.nextDouble());
                    System.out.printf("Fahrenheit: %.2f\n", converter.ConvertCelsiusToFahrenheit());
                    break;

                case 4:
                    System.out.print("Enter Fahrenheit: ");
                    converter.setFahrenheit(scanner.nextDouble());
                    System.out.printf("Celsius: %.2f\n", converter.ConvertFahrenheitToCelsius());
                    break;

                case 5:
                    System.out.print("Enter US Dollars: ");
                    converter.setUsDollars(scanner.nextDouble());
                    System.out.printf("Philippine Pesos: %.2f\n", converter.ConvertUSDollarsToPhilippinePesos());
                    break;

                case 6:
                    System.out.print("Enter Philippine Pesos: ");
                    converter.setPhilippinePesos(scanner.nextDouble());
                    System.out.printf("US Dollars: %.2f\n", converter.ConvertPhilippinePesosToUSDollars());
                    break;

                case 7:
                    System.out.println("Bounce nako yah...");
                    break;

                default:
                    System.out.println("Negats na ilip mo oma, type ka uli");
            }

        } while (choice != 7);

        scanner.close();
    }
}
