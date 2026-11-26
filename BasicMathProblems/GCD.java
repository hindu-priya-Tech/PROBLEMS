package BasicMathProblems;

import java.util.Scanner;

public class GCD {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter the value for num 1: ");
		int num1 = scan.nextInt();
		System.out.println("Enter the value for num 2: ");
		int num2 = scan.nextInt();
		
		
		int gdc = findGDC(num1 , num2);
		System.out.println("GDC of both given number is : " + gdc);
		
    }
	
	static int findGDC(int num1 , int num2) {
		
		while(num2 != 0) {
			
			int temp = num1 % num2;
			num1 = num2;
			num2 = temp;
		}
		
		return num1;
	}

}
