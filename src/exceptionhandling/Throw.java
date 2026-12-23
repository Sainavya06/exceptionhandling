package exceptionhandling;

public class Throw {
public static void main(String[] args) {
	int age=19; //here if the  age is greater than 18 then it prints eligile
	if(age<18) {
		throw new ArithmeticException(
			"Not eligible to vote"
		);
	}
	System.out.println("eligible");
	}
}

