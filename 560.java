class Solution {
    public int subarraySum(int[] nums, int k) {
        int count=0;
        if(nums.length==1&&nums[0]==k){
            return 1;
        }

        for(int i=0;i<nums.length;i++){
            int sum=0;

            for(int j=i;j<nums.length;j++){
                
                sum=sum+nums[j];
                if(sum==k){
                    count+=1;
                }
            }
        }
        return count;
    }
}