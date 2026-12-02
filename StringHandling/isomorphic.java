package StringHandling;

public class isomorphic {
	public static void main(String[] args) {
		String s1 = "mom";
        String s2 = "dad";
        boolean result = true;
        if (s1.length() != s2.length()) {
            result = false;
        } else {
            for (int i = 0; i < s1.length(); i++) {
                for (int j = 0; j < s1.length(); j++) {
                	 if ((s1.charAt(i) == s1.charAt(j)) && (s2.charAt(i) != s2.charAt(j))) {
                             result = false;
                             break;
                         }
                	 if((s2.charAt(i)==s2.charAt(j))&&(s1.charAt(j)!=s1.charAt(j))) {
                         result = false;
                         break;
                     }
                 }
                 if (!result) {
                     break;
                 }
             }
         }
         System.out.println(result);
     }
 }