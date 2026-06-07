import java.io.*;
import java.util.Scanner;

public class WriteTemperatureObjects {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in);
             ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("temperatureObject.dat"))) {

            System.out.print("Enter number of cities: ");
            int count = input.nextInt();

            for (int i = 1; i <= count; i++) {
                System.out.println("\nCity " + i);
                System.out.print("Enter city name: ");
                String cityName = input.next();
                System.out.print("Enter temperature: ");
                double temp = input.nextDouble();

                TemperatureRecord record = new TemperatureRecord(cityName, temp);
                out.writeObject(record);
            }

            System.out.println("\nTemperature objects saved successfully.");

        } catch (IOException e) {
            System.out.println("Error writing object to file: " + e.getMessage());
        }
    }
}
