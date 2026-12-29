package Lemda;
import java.util.stream.*;
public class StreamGenerate {
public static void main(String[] args) {
	Stream.generate(()->"Ganesh").limit(5).forEach(System.out::println);
	Stream.iterate(1, n->n+1).limit(10).forEach(System.out::println);
}
}
