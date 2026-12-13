# 5. Longest Palindromic Substring

### Difficulty: Medium

## Description
Given a string s, return the longest palindromic substring in s.

 
Example 1:


Input: s = "babad"
Output: "bab"
Explanation: "aba" is also a valid answer.


Example 2:


Input: s = "cbbd"
Output: "bb"


 
Constraints:


	1 <= s.length <= 1000
	s consist of only digits and English letters.

## Submission Details
- **Status**: Accepted
- **Runtime**: 19
- **Memory**: 46680000
- **Language**: java

## Code
```java
class Solution {
    public String longestPalindrome(String s) {
        if (s.length() <= 1) {
            return s;
        }
        String max = s.substring(0, 1);
        for (int i = 0; i < s.length(); i++) {
            String odd = expand(s, i, i);
            String even = expand(s, i, i + 1);

            if (max.length() < odd.length()) {
                max = odd;
            }
            if (max.length() < even.length()) {
                max = even;
            }
        }
        return max;
    }

    public String expand(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }

        return s.substring(left + 1, right);
    }
}
```
