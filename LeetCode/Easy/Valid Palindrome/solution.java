class Solution {
    public boolean isPalindrome(String s) {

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

// class Solution {
//     public boolean isPalindrome(String str) {
//         String clean = "";
//         for (int i = 0; i < str.length(); i++) {
//             char ch = str.charAt(i);
//             if (Character.isLetterOrDigit(ch)) {
//                 clean += Character.toLowerCase(ch);
//             }
//         }

//         String reverse = "";
//         for (int i = clean.length() - 1; i >= 0; i--) {
//             reverse += clean.charAt(i);
//         }
//         return clean.equals(reverse);
//     }
// }



