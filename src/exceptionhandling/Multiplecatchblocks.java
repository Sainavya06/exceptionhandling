package exceptionhandling;

public class Multiplecatchblocks {
public static void main(String[] args) {
	try {
		int a=10/0;
		int arr[]= {10,40,67,89};
		System.out.println(arr[5]);
	}
	catch(ArithmeticException e) {
		System.out.println("ArithmeticException");
	}
	catch(ArrayIndexOutOfBoundsException e) {
		System.out.println(e.getMessage());
	}
	catch(Exception e) {
		System.out.println("General error");
	}
}
}
