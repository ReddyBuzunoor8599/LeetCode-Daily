class Solution {
    public void sortColors(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
                map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int count=0;
        for(int i=0;i<=2;i++){
            for(int j=0;j<map.getOrDefault(i,0);j++){
                nums[count]=i;            
                count+=1;

            }

        }
            
        
    }
}