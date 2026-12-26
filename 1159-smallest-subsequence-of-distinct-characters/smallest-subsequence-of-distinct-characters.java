class Solution {
    public String smallestSubsequence(String s) {
        int[] last = new int[26];
        boolean[] visited = new boolean[26];

        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }

        StringBuilder st = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);
            int idx = ch - 'a';

            if (visited[idx]) {
                continue;
            }

            while (st.length() > 0 &&
                   st.charAt(st.length() - 1) > ch &&
                   last[st.charAt(st.length() - 1) - 'a'] > i) {

                char removed = st.charAt(st.length() - 1);
                st.deleteCharAt(st.length() - 1);

                visited[removed - 'a'] = false;
            }

            st.append(ch);
            visited[idx] = true;
        }

        return st.toString();
    }
}