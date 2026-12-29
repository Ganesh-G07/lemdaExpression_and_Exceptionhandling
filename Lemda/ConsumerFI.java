package Lemda;
import java.util.function.Consumer;
public class ConsumerFI {
	static void display(String name) {
		System.out.println(name);
	}
public static void main(String[] args) {
	Consumer<String> s=name -> System.out.println("Student name: "+name);
	Consumer<Integer> r=mark -> System.out.println("Student Marks: "+mark);
	Consumer<String> d=ConsumerFI::display;
	d.accept("Nothing");
	s.accept("Ganesh");
	r.accept(100);
}
}
