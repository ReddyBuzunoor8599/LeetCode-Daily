class Solution {
    public char findTheDifference(String s, String t) {
        char [] sarr=s.toCharArray();
        char [] tarr=t.toCharArray();
        Arrays.sort(sarr);
        Arrays.sort(tarr);
        String ss=new String(sarr);
        String ts=new String(tarr);
        for(int i=0;i<s.length();i++){
            if(ss.charAt(i)!=ts.charAt(i)){
                return ts.charAt(i);
            }
        }
        return ts.charAt(ts.length()-1);
    }
}