package ExceptionHandling;
class InsufficientBalanceException extends Exception{
	InsufficientBalanceException(String name){
	super(name);
}
}
public class CustomException{
	static void withdraw(int bal,int amo) throws InsufficientBalanceException{
		if(amo>bal) {
			throw new InsufficientBalanceException("Insufficient Balance");
}
		System.out.println("WIthdraw completed");
}
	public static void main(String[] args) {
		int bal=1000;
		try {
			withdraw(bal, 500);
		}
		catch(InsufficientBalanceException e) {
			System.out.println(e.getMessage());
		}
	}
}
