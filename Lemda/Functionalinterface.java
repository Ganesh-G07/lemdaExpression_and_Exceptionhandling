package Lemda;
interface message{
	void show();
}
public class Functionalinterface {
public static void main(String[] args) {
	message m=new message(){
		public void show() {
			System.out.println("This is output");
		}
	};
	m.show();
}
}
