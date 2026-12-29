package ExceptionHandling;

public class NestedTryCatch {
public static void main(String[] args) {
	try {
		System.out.println("Outer try");
		try {
		int a=10/0;
		}
		catch(ArithmeticException e) {
			System.out.println("Inner catch");
		}
		int[] arr= {10,20,30};
		System.out.println(arr[6]);
	}catch(ArrayIndexOutOfBoundsException e) {
		System.out.println(e.getMessage());
	}
}
}
