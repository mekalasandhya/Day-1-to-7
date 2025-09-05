package Practice;

import java.util.Scanner;

public class SumOfDigits {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the numbers");
		int number=sc.nextInt();
		int sum=0;
		int i;
		for(i=number;i<0;i=i/10) {
		   number=number%10;
		   sum=sum+number;
		   System.out.println("Sum of numbers is"+sum);
		}
	sc.close();
	}

}
