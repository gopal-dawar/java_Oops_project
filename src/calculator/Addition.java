package calculator;

public class Addition extends Calculation {

	@Override
	public int addition(int a, int b, int c, int d, int e) {
		int sum = 0;
		if (a != 0 && b != 0 && c != 0 && d != 0 && e != 0) {
			sum = a + b + c + d + e;
		} else if (a != 0 && b != 0 && c != 0 && d != 0) {
			sum = addition(a, b, c, d);
		} else if (a != 0 && b != 0 && c != 0) {
			sum = addition(a, b, c);
		} else if (a != 0 && b != 0) {
			sum = addition(a, b);
		}
		return sum;
	}
	
	
	public int addition(int a, int b) {
		return a + b;
	}

	public int addition(int a, int b, int c) {
		return a + b + c;
	}

	public int addition(int a, int b, int c, int d) {
		return a + b + c + d;
	}

}
