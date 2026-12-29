package Lemda;
import java.util.function.Function;
public class FunctionInterface {
public static void main(String[] args) {
	Function<Integer, Integer> a= n-> n*n;
	System.out.println(a.apply(5));
	System.out.println(a.apply(12));
}
}