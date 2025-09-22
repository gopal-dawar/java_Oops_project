package calculator;

public class Substraction extends Calculation {

	@Override
	public int substraction(int a, int b, int c, int d, int e) {
		int sub = 0;
		if (a != 0 && b != 0 && c != 0 && d != 0 && e != 0) {
			sub = a - b - c - d - e;
		} else if (a != 0 && b != 0 && c != 0 && d != 0) {
			sub = substraction(a, b, c, d);
		} else if (a != 0 && b != 0 && c != 0) {
			sub = substraction(a, b, c);
		} else if (a != 0 && b != 0) {
			sub = substraction(a, b);
		}
		return sub;
	}

	public int substraction(int a, int b) {
		return a - b;
	}

	public int substraction(int a, int b, int c) {
		return a - b - c;
	}

	public int substraction(int a, int b, int c, int d) {
		return a - b - c - d;
	}

}
