package ExceptionHandling;

public class ExceptionX {
public static void main(String[] args) {
	try {
		int a=10,b=0;
		System.out.println(a/b);
	}
	catch(Exception e) {
		System.out.println("Can't divide by zero");
		System.out.println(e.getMessage());
	}
	finally{
		System.out.println("Code completed");
	}
}
}
