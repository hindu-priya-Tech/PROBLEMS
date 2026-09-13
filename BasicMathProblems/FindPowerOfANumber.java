package BasicMathProblems;

public class FindPowerOfANumber {

	public static void main(String[] args) {
	}

	class Solution {
	    public int reverseExponentiation(int n) {
	        // code here
	        
	        int original=n;
	           int rev=0;

	           while(n>0)
	           {
	               int digit=n%10;
	               rev=rev*10+digit;
	               n=n/10;
	           }

	           int result=1;

	           for(int i=1;i<=rev;i++)
	           {
	               result=result*original;
	           }

	           return result;
	    }
	}

}

