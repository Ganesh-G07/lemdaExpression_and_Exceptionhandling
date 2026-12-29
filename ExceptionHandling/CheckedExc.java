package ExceptionHandling;

import java.io.FileReader;

public class CheckedExc {
public static void main(String[] args) {
	try {
		FileReader file=new FileReader("STD.txt");
		System.out.println("FIle is opened");
		file.close();
	}
	catch(Exception e) {
		System.out.println(e.getMessage());
	}
}
}
