package BasicMathProblems;

import java.util.Scanner;

public class PalindromeNumber {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		int num = scan.nextInt();
		boolean ans = checkPalindrome(num);
		System.out.println(ans);

	}
	
	static boolean checkPalindrome(int num) {
		
		int original = num;
		int reverse = 0;
		
		while(num > 0) {
			int digit = num % 10;
			reverse = reverse * 10 + digit;
			num = num / 10;
			
		}
		
		if(reverse == original) {
			return true;
		}
		
		return false;
	}

}
