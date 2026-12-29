package Lemda;
import java.util.function.Predicate;
public class Predicatee {
public static void main(String[] args) {
	Predicate<Integer> result=mark-> mark >=40;
	System.out.println("Student 1 "+result.test(25));
	System.out.println("Student 2 "+result.test(75));
}
}
