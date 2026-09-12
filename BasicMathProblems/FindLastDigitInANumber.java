package BasicMathProblems;

public class FindLastDigitInANumber {

	public static void main(String[] args) {

	}	
	class Solution {
	    public int getLastDigit(String a, String b) {
	        // code here
	        int base = a.charAt(a.length() - 1) - '0';

	                if (b.equals("0")) {
	                    return 1;
	                }

	                int exponent = 0;

	                for (int i = 0; i < b.length(); i++) {
	                    exponent = (exponent * 10 + (b.charAt(i) - '0')) % 4;
	                }

	                int result = 1;

	                for (int i = 0; i < exponent; i++) {
	                    result = (result * base) % 10;
	                }

	                if (exponent == 0) {
	                    exponent = 4;
	                    result = 1;

	                    for (int i = 0; i < exponent; i++) {
	                        result = (result * base) % 10;
	                    }
	                }

	                return result;
	    }
	};

}
