import java.io.*;
import java.util.Scanner;

public class WriteStudents {

	public static void main(String[] args) {
		
		Scanner inp = new Scanner(System.in);
		
		System.out.print("Enter file name: ");
		String fileName1 = inp.nextLine();
		
		System.out.print("Enter num of students: ");
		int num = inp.nextInt();
		inp.nextLine();
		
		try (PrintWriter outp = new PrintWriter(fileName1))
		{
			for (int i = 1; i <= num; i++) {
				System.out.println("\nPerson " + i +":");
				System.out.print("Enter name: ");
				String Name = inp.nextLine();
				
				System.out.print("Enter ID: ");
				int ID = inp.nextInt();
				
				System.out.print("Enter GPA: ");
				double GPA = inp.nextDouble();
				inp.nextLine();
				
				outp.print("\nEnter name: " + Name + "\nEnter ID: " + ID + 
						"\nEnter GPA: " + GPA + "\n-------\n");
			}
			System.out.println("Data entered successfully.");
			
			} catch (IOException e) {
				System.out.println("Error in file creation.");
				
				inp.close();
			}
	}
}
