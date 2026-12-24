class Solution {
    public boolean validPalindrome(String str) {
        int l = 0, r = str.length() - 1;
        char[] s = str.toCharArray();
        int diff = 0;

        while (l < r) {
            if (s[l] != s[r]) {
                int nl = l + 1, nr = r;
                boolean flag = true;

                while (nl < nr) {
                    if (s[nl] != s[nr]) {
                        flag = false;
                        break;
                    }

                    nl++;
                    nr--;
                }

                if (flag) {
                    return true;
                }
                
                r--;
                while (l < r) {
                    if (s[l] != s[r]) {
                        return false;
                    }

                    l++;
                    r--;
                }
            }

            l++;
            r--;
        }

        return true;
    }
}