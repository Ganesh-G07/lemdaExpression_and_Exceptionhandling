package Lemda;
interface calculator{
	int display(int a,int b);
}
public class LEMultileparameter {
public static void main(String[] args) {
	calculator c=(a,b)->{
		return a+b;
	};
	System.out.println(c.display(1, 1));
}
}
