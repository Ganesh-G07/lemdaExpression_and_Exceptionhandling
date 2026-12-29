package Lemda;
interface cal{
	int mul(int a,int b);
}
public class LEWithoutbresis {
	public static void main(String[] args) {
		cal c=(a,b)-> a*b;
		System.out.println(c.mul(2, 2));
	}
	}
