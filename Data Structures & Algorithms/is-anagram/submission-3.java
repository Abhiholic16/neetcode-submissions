class Solution {
    public boolean isAnagram(String s, String t) {
        boolean is=true;
      char [] s1=s.toCharArray();
       char [] s2=t.toCharArray();
        Arrays.sort(s1);
        Arrays.sort(s2);
        if(s1.length==s2.length){
        for(int i=0;i<s1.length;i++){
           if(s1[i]!=s2[i]){
            is=false;
           }
        }
        }
        else if(s1.length!=s2.length){
            is=false;
        }
        return is;
    }
}
