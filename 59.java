class Solution {
    public int[][] generateMatrix(int n) {
        int arr[][]=new int[n][n];
        int left=0;
        int right=n-1;
        int top=0;
        int bottom=n-1;
        int count=1;
        while(top<=bottom && left<=right ){
            for(int i=left;i<=right;i++){
                arr[top][i]=count;
                count=count+1;
            }
            top++;
            for(int j=top;j<=bottom;j++){
                arr[j][right]=count;
                count=count+1;
            }
            right--;
            for(int k=right;k>=left;k--){
                arr[bottom][k]=count;
                count=count+1;
            }
            bottom--;
            for(int l=bottom;l>=top;l--){
                arr[l][left]=count;
                count=count+1;
            }
            left++;
        }
        return arr;
        
    }
}