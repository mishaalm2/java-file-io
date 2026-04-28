import java.io.*;

public class ReadTemperature {
    public static void main(String[] args) {
        try (DataInputStream input = new DataInputStream(new FileInputStream("temperature.dat"))) {
            System.out.println("The file is opened.\n");
            int cityCount = 1;

            while (input.available() > 0) {
                String name = input.readUTF();
                double temp = input.readDouble();

                System.out.println("City " + cityCount++);
                System.out.println("City name: " + name);
                System.out.println("Temperature: " + temp + "\n");
            }
            System.out.println("All city temperature records were read.");
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
