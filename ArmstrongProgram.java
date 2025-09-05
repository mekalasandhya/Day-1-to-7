package Practice;

import java.util.Scanner;

public class ArmstrongProgram {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int number=sc.nextInt();
		int originalNumber=number;
		int sum=0;
		int order=String.valueOf(number).length();
		while(number>0) {
			int digit=number%10;
			sum+=Math.pow(digit,order);
			number=number/10;
			}
		if(originalNumber==sum) {
			System.out.println(originalNumber+"is armstrong");
		}else {
			System.out.println("is not armstrong");
		}
		sc.close();
	}
}
