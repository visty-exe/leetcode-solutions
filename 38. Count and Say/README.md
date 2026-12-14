# 38. Count and Say

### Difficulty: Medium

## Description
The count-and-say sequence is a sequence of digit strings defined by the recursive formula:


	countAndSay(1) = "1"
	countAndSay(n) is the run-length encoding of countAndSay(n - 1).


Run-length encoding (RLE) is a string compression method that works by replacing each maximal group of consecutive identical characters with the concatenation of the length of the group followed by the character itself. For example, to compress the string "3322251" we replace "33" with "23", replace "222" with "32", replace "5" with "15", and replace "1" with "11". Thus the compressed string becomes "23321511".

Given a positive integer n, return the nth element of the count-and-say sequence.

 
Example 1:


Input: n = 4

Output: "1211"

Explanation:


countAndSay(1) = "1"
countAndSay(2) = RLE of "1" = "11"
countAndSay(3) = RLE of "11" = "21"
countAndSay(4) = RLE of "21" = "1211"



Example 2:


Input: n = 1

Output: "1"

Explanation:

This is the base case.


 
Constraints:


	1 <= n <= 30


 
Follow up: Could you solve it iteratively?

## Submission Details
- **Status**: Accepted
- **Runtime**: 7
- **Memory**: 42880000
- **Language**: java

## Code
```java
class Solution {
    public String countAndSay(int n) {
        String s = "1";
        for (int i = 0; i < n - 1; i++) {
            int j = 0;
            StringBuilder sb = new StringBuilder();
            while (j < s.length()) {
                int count = 0;
                char ch = s.charAt(j);

                while (j < s.length() && s.charAt(j) == ch) {
                    j++;
                    count++;
                }
                sb.append(count).append(ch);
            }
            s = sb.toString();
        }
        return s;
    }
}
```
