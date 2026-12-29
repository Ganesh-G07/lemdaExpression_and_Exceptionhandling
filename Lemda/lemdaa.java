package Lemda;

public class lemdaa {
public static void main(String[] args) {
	Runnable r=()->{
		System.out.println("Ganesh");
	};
	r.run();
	Thread t=new Thread();
	t.start();
}
}
