package StringHandling;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstring {

    public static int findLongestSubstring(String str) {

        Set<Character> set = new HashSet<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < str.length(); right++) {

            char ch = str.charAt(right);

            while (set.contains(ch)) {
                set.remove(str.charAt(left));
                left++;
            }

            set.add(ch);

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {

        String str = "abcabcbb";

        int result = findLongestSubstring(str);

        System.out.println("Input: " + str);
        System.out.println("Longest substring length: " + result);
    }
}
