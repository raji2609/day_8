
public class ExceptionHandle {
	
	public static void main(String[] args) {
		try {
			int c = 4/0;
			System.out.println(c);
		}catch(ArithmeticException e) {
			System.out.println("A number divided by zero");
		}
		System.out.println("***End of the program ***");
	}

}
