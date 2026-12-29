package Lemda;
import java.util.*;
import java.util.stream.*;
public class Arraylist {
public static void main(String[] args) {
	List<String> s=Arrays.asList("Java","React","Flutter");
	List<Integer> num=Arrays.asList(48,10,20,20,35,40,45,10);
	//Filter,stream
	num.stream()
	.filter(n->n>=25)
	.forEach(System.out::println);
	System.out.println("\n\n");
	//Map,Filter,collect
	String g=num.stream()
	.filter(n->n>=25)
	.map(String::valueOf)
	.collect(Collectors.joining(" "));
	System.out.println("\n\n");
	//print
	System.out.println(g);
	s.forEach(System.out::println);
	System.out.println("\n\n");
	//Filter
	num.stream().filter(n-> n%2==0).forEach(System.out::println);
	System.out.println("\n\n");
	//Map
	s.stream().map(String::toUpperCase).forEach(System.out::println);
	System.out.println("\n\n");
	//Distinct
	num.stream().distinct().forEach(System.out::println);
	System.out.println("\n\n");
	//sorted
	num.stream().sorted().forEach(System.out::println);
	System.out.println("\n\n");
	//sorted(comparator)
	num.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
	System.out.println("\n\n");
	//MAX
	int min=num.stream().min(Integer::compareTo).orElseThrow();
	System.out.println(min);
	System.out.println("\n\n");
	//MAX
	int max=num.stream().max(Integer::compareTo).orElseThrow();
	System.out.println(max);
}
}
