package Lemda;
import java.util.function.Supplier;
import java.util.Random;
import java.util.Scanner;
public class SupplierFI {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	Supplier<Integer> ran=()->new Random().nextInt(100000, 1000000);
	int b=ran.get();
	System.out.println(b);
	int a=sc.nextInt();
	if(a==b) {
		System.out.println("True");
	}else System.out.println("False");
}
}
