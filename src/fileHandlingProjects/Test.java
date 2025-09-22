package fileHandlingProjects;

import java.util.Scanner;

public class Test {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Student s = new Student();

		System.err.println("Welcome to Student portal!");
		int choice = 0;
		do {
			System.out.println();
			System.out.println("1. Add data");
			System.out.println("2. print data");
			System.out.println("3. Exit");

			System.out.println("Enter your choice : ");
			choice = sc.nextInt();
			switch (choice) {
			case 1: {
				System.err.println("How many student we can add : ");
				int size = sc.nextInt();
				for (int i = 0; i < size; i++) {
					s.addData();
					if (i < size - 1) {
						System.err.println("Enter next student data : ");
					} else {
						System.out.println("Successfully added data");
					}
				}
				break;
			}
			case 2: {
				s.functionalityHandl();
				
				break;
			}
			default:
				System.out.println("Exit..");
			}
		} while (!(choice == 3));
		sc.close();
	}
}
