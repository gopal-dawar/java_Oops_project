package calculator;

import java.util.Scanner;

public class Test {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("How many numbers : ");
		int size = sc.nextInt();
		int num1 = 0;
		int num2 = 0;
		int num3 = 0;
		int num4 = 0;
		int num5 = 0;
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
			
		}
	}
}
