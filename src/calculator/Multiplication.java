package calculator;

public class Multiplication extends Calculation {

	@Override
	public int multiplication(int a, int b, int c, int d, int e) {
		int mul = 0;

		if (a != 0 && b != 0 && c != 0 && d != 0 && e != 0) {
			mul = a * b * c * d * e;
		} else if (a != 0 && b != 0 && c != 0 && d != 0) {
			mul = multiplication(a, b, c, d);
		} else if (a != 0 && b != 0 && c != 0) {
			mul = multiplication(a, b, c);
		} else if (a != 0 && b != 0) {
			mul = multiplication(a, b);
		}
		return mul;
	}

	public int multiplication(int a, int b) {
		return a * b;
	}

	public int multiplication(int a, int b, int c) {
		return a * b * c;
	}

	public int multiplication(int a, int b, int c, int d) {
		return a * b * c * d;
	}

}
