package ExceptionHandling;

public class NOFormatException {
	public static void main(String[] args) {
		String value = "NNN";
		try {
			int num = Integer.parseInt(value);
			System.out.println(num);
		} catch (NumberFormatException e) {
			System.out.println("Invalid num format");
			System.out.println(e.getMessage());
		}
	}
}
