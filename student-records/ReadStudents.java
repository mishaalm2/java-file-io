import java.io.*;
import java.util.Scanner;

public class ReadStudents {

	public static void main(String[] args) {
		
	    Scanner inp = new Scanner(System.in);

        System.out.print("Enter file name to read: ");
        String fileName = inp.nextLine();

        try (
            Scanner fileInp = new Scanner(new File(fileName))
        ) {
            System.out.println("\nFile Content:\n");

            while (fileInp.hasNextLine()) {
                String line = fileInp.nextLine();
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("File not found.");
        }

        inp.close();
    }
}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	
/*
 
        Scanner inp = new Scanner(System.in);

        System.out.print("Enter file name to read: ");
        String fileName = inp.nextLine();

        try (
            Scanner fileInp = new Scanner(new File(fileName1))
        ) {
            System.out.println("\nFile Content:\n");

            while (fileInp.hasNextLine()) {
                String line = fileInp.nextLine();
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("File not found.");
        }

        inp.close();
    }
}

*/
