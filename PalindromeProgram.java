package Practice;

import java.util.Scanner;

public class PalindromeProgram {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string");
		String str=sc.nextLine();
		String rev=new StringBuilder(str).reverse().toString();
		if(str.equals(rev)) {
			System.out.println("String is palindrome");
		}else {
			System.out.println("string is not palindrome");
		}
		sc.close();

	}

}
