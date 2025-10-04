import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Scanner;

class Student {
	private String name;
	private String address;
	private double gpa;
	
	public Student(String name, String address, double gpa) {
		this.name = name;
		this.address = address;
		this.gpa = gpa;
	}
	
	public String getName() {
		return name;
	}
	
	public String getAddress() {
		return address;
	}
	
	public double getGpa() {
		return gpa;
	}
	
	@Override
	public String toString() {
		return String.format("Name: %s, Address: %s, GPA: %.2f", name, address, gpa);
	}
}

public class StudentDataEntry {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		LinkedList<Student> students = new LinkedList<>();
		String decision;
		
		do {
			System.out.print("Enter student name: ");
			String name = scanner.nextLine();
			
			System.out.print("Enter student address: ");
			String address = scanner.nextLine();
			
			double gpa = -1;
			while (true) {
				System.out.print("Enter student GPA (0.0 - 4.0): ");
				String gpaInput = scanner.nextLine();
				try {
					gpa = Double.parseDouble(gpaInput);
					if ((gpa >= 0.0) && (gpa <= 4.0)) {
						break;
					} else {
						System.out.println("GPA must be between 0.0 and 4.0. Try again.");
					}
				} catch (NumberFormatException e) {
					System.out.println("Invalid GPA input. Please enter a numeric value.");
				}
			}
			
			students.add(new Student(name, address, gpa));
			
			System.out.print("Do you want to enter another student? (yes/no): ");
			decision = scanner.nextLine().trim().toLowerCase();
			
		} while (decision.equals("yes"));
		
		Collections.sort(students, Comparator.comparing(Student::getName));
		
		try (BufferedWriter writer = new BufferedWriter(new FileWriter("students.txt"))) {
			for (Student s : students) {
				writer.write(s.toString());
				writer.newLine();
			}
			System.out.println("\nStudent data saved to student.txt");
		} catch (IOException e) {
			System.out.println("Error writing to file: " + e.getMessage());
		}
		
		scanner.close();
	}
}