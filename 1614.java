class Solution {
    public int maxDepth(String s) {
        int max=0;
        int ret=0;
        int left=0;
        int right=0;
        for(int i=0;i<s.length();i++){

            char ch=s.charAt(i);
            if(ch=='('){
               right=right+1;
            }
            else if(ch==')'){
                left=left+1;
            }
            max=(right-left);
            if(max>ret){
                ret=max;
            }
        }
        return ret;
    }
}