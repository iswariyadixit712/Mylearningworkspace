package week1.day2;

public class FibonacciSeries {

	public static void main(String[] args) {
		int a =8;
		int b = 0;
		int c = 1;

		for(int i=1; i<=a;i++) {
			System.out.println(b + " ");

			int d= b+c;
			b=c;
			c=d;
		}

	}

}
