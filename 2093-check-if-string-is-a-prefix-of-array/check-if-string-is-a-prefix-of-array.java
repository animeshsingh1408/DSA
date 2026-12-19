class Solution {
    public boolean isPrefixString(String s, String[] words) {
        // int n=s.length(),c=0,m=words.length;
        // for(int i=0;i<m;i++){
        //     String p=words[i];
        //     for(int j=0;j<p.length();j++){
        //          if(c==n)
        //         break;
        //         if(s.charAt(c)!=p.charAt(j)){
        //         return false;
        //         }
        //         c++;
               
        //     }
        // }
        // return true;

        int m=words.length;
        StringBuilder sb= new StringBuilder();
        for(int i=0;i<m;i++){
            sb.append(words[i]);
            if(sb.toString().equals(s))
            return true;
            if(sb.length()>s.length())
            return false;
        }
        return false;
    }
}