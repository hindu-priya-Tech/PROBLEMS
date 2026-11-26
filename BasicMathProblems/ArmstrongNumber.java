package BasicMathProblems;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		int num = scan.nextInt();
		boolean ans = checkArmstrongNumber(num);
		System.out.println(ans);

	}
	
	static boolean checkArmstrongNumber(int num) {
		
		int original = num;
		int sum = 0;
		
		while(num > 0) {
			
			int digit = num % 10;
			sum = sum + (digit * digit * digit);
			num = num / 10;
		}
		
		if (sum == original) {
			return true;
		}
		
		return false;
	}

}
