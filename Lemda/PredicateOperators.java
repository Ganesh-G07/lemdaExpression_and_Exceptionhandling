package Lemda;
import java.util.function.Predicate;
public class PredicateOperators {
public static void main(String[] args) {
	Predicate<Integer> g1=n-> n>10;
	Predicate<Integer> g2=n-> n<30;
	System.out.println(g1.and(g2).test(22));
	System.out.println(g1.or(g2).test(9));
	System.err.println(g1.negate().test(33));
}
}
