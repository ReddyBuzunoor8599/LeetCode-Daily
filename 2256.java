class Solution {
    public int minimumAverageDifference(int[] nums) {
        int priavg[]=new int[nums.length];
        int sufavg[]=new int[nums.length];

        int n=nums.length;
        
        long sum=0;
        for(int i=0;i<nums.length;i++){            
            priavg[i]=(int)((sum+nums[i])/(i+1));
            sum=sum+nums[i];
        }


        for(int i=0;i<nums.length-1;i++){
           sufavg[i]=(int)((sum-nums[i])/(n-i-1));
           
           sum=sum-nums[i];
        }
        int ind=0;
        int min=Math.abs(priavg[0]-sufavg[0]);
        for(int i=1;i<nums.length;i++){       
            if(min>Math.abs(priavg[i]-sufavg[i])){
                min=Math.abs(priavg[i]-sufavg[i]);
                ind=i;
            }
        }
        return ind;
    }
}