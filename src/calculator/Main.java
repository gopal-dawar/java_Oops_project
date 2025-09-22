package calculator;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Calculation c;
		System.out.println("1. Addition");
		System.out.println("2. Substraction");
		System.out.println("3. Multiplication");
		System.out.println("Enter operation : ");
		int choice = sc.nextInt();

		sc.nextLine();
		System.out.println("How many numbers : ");
		int size = sc.nextInt();
		int num1 = 0;
		int num2 = 0;
		int num3 = 0;
		int num4 = 0;
		int num5 = 0;
		System.out.println("Enter numbers : ");
		for (int i = 1; i <= size; i++) {
			if (size == 2) {
				num1 = sc.nextInt();
				num2 = sc.nextInt();
			} else if (size == 3) {
				num1 = sc.nextInt();
				num2 = sc.nextInt();
				num3 = sc.nextInt();

			} else if (size == 4) {
				num1 = sc.nextInt();
				num2 = sc.nextInt();
				num3 = sc.nextInt();
				num4 = sc.nextInt();
			} else if (size == 5) {
				num1 = sc.nextInt();
				num2 = sc.nextInt();
				num3 = sc.nextInt();
				num4 = sc.nextInt();
				num5 = sc.nextInt();
			}
			switch (choice) {
			case 1: {
				c = new Addition();
				int sum = c.addition(num1, num2, num3, num4, num5);
				System.out.println("Addition : " + sum);
				break;
			}
			case 2: {
				c = new Substraction();
				int sum = c.substraction(num1, num2, num3, num4, num5);
				System.out.println("Substraction : " + sum);
				break;
			}
			case 3: {
				c = new Multiplication();
				int mul = c.multiplication(num1, num2, num3, num4, num5);
				System.out.println("Multiplication : " + mul);
				break;
			}
			default:
				System.out.println("Exit");
			}

		}

		sc.close();
	}
}
