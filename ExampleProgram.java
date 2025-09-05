package Practice;

import java.util.Scanner;

public class ExampleProgram {

	public static void main(String[]args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the number");
	int number=sc.nextInt();
	int originalNumber=number;
	int reverseNumber=0;
	while(number!=0) {
		int reminder=number%10;
		reverseNumber=reverseNumber*10+reminder;
		number/=10;
	}
	System.out.println("Reverse of number:"+originalNumber+"is"+reverseNumber);
	sc.close();
}
}