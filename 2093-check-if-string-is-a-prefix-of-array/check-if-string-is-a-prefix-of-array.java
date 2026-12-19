class Solution {
    public boolean isPrefixString(String s, String[] words) {
int n = s.length(), c = 0, m = words.length;

        for (int i = 0; i < m; i++) {
            String p = words[i];
            for (int j = 0; j < p.length(); j++) {
                if (c == n)
                    return false;

                if (s.charAt(c) != p.charAt(j)) {
                    return false;
                }
                c++;
            }

            if (c == n)
                return true;
        }

        return false;
    }
}