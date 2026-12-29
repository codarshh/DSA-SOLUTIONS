class Solution {
    boolean isPalindrome(String s) {
        // code here
        
                StringBuilder sb = new StringBuilder();

                for (int i = 0; i < s.length(); i++) {
                    char ch = s.charAt(i);
                    if ((ch >= 'a' && ch <= 'z') ||
                        (ch >= 'A' && ch <= 'Z') ||
                        (ch >= '0' && ch <= '9')) {

                        sb.append(Character.toLowerCase(ch));
                    }
                }
                String str = sb.toString();
                int n = str.length();
                int lo = 0;
                int hi = n - 1;
                while (lo < hi) {
                    if (str.charAt(lo) != str.charAt(hi)) {
                        return false;
                    }
                    lo++;
                    hi--;
                }

                return true;
    }
}