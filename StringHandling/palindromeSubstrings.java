package StringHandling;

public class palindromeSubstrings {

	public static void main(String[] args) {
		String str="malayalam";
		System.out.println("palindromes");
		for(int i=0;i<str.length();i++) {
			for(int j=i+1;j<str.length();j++) {
				String sub=str.substring(i,j);
				if(isPalindrome(sub)&&sub.length()>1) {
					System.out.println(sub);
				}
			}
		}

	}
	static boolean isPalindrome(String sub) {
		int left=0;
		int right=sub.length()-1;
		while(left<right) {
			if(sub.charAt(left)!=sub.charAt(right)) {
				return false;
			}
			left++;
			right--;
		}
		return true;
	}

}
