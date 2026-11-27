package BasicMathProblems;

import java.util.Scanner;

public class PerfectNumbers {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int num = scan.nextInt();
		boolean ans = findPN(num);
		System.out.println(ans);
	}
	static boolean findPN(int num) {
		
		if(num == 0 || num < 0) {
			return false;
		}
		int sum =0;
		for(int i =1 ; i < num; i++) {
			if(num % i == 0) {
				sum += i;
			}
		}
		
		return sum == num;
		
	}

}
