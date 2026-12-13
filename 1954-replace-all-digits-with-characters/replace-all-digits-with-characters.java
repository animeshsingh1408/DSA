class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        int n=s.length();
        for(int i=1;i<n;i+=2){
            int p=sb.charAt(i-1);
            int q=sb.charAt(i)-'0';
            p+=q;
            char ch=(char)p;
            sb.setCharAt(i, ch);
        }
        return sb.toString();
    }
}