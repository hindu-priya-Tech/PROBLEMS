package BasicMathProblems;

import java.util.ArrayList;

import java.util.Scanner;

public class FindAllDivisors {

	public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();
		
		System.out.println("Enter a value : ");
		int num = scan.nextInt();
		
//	    findCD(num);
		
		for (int i = 1; i <= num; i++) {
			
			if(num % i == 0) {
				list.add(i);
			}
		}
		
		
		System.out.println(list);
		
		
	}
	
	

}
