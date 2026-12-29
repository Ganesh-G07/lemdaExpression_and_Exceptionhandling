package ExceptionHandling;
import java.io.*;
public class Throwsss {
static void readFile() throws IOException{
	FileReader file=new FileReader("Sunil.txt");
	file.close();
}
public static void main(String[] args) {
	try {
		readFile();
	}
	catch(IOException e) {
		System.out.println("File error");
	}
}
}
