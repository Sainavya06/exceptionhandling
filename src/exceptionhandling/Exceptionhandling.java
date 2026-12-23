package exceptionhandling;

public class Exceptionhandling {
public static void main(String[] args) {
	try {
		int a=10;
		int b=5;
		int r=a/b;
System.out.println(r);
}
	catch(Exception e) {
		System.out.println("Cant divide by zero");
		System.out.println(e.getMessage());
		}
}
}
