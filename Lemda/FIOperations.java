package Lemda;
import java.util.function.Function;
public class FIOperations {
public static void main(String[] args) {
	Function<Integer, Integer> m1=n-> n*5;
	Function<Integer, Integer> m2=n-> n+6;
	System.out.println(m1.andThen(m2).apply(4));
	System.out.println(m1.compose(m2).apply(5));
}
}
