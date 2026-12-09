class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> map=new HashMap<>();
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<(nums1.length>=nums2.length?nums1.length:nums2.length);i++){
            if(nums1.length>=nums2.length){
                map.put(nums1[i],map.getOrDefault(nums1[i],0)+1);
            }
            if(nums1.length<nums2.length){
                map.put(nums2[i],map.getOrDefault(nums2[i],0)+1);
            }
        }
        for(int i=0;i<(nums1.length<=nums2.length?nums1.length:nums2.length);i++){
            if(nums1.length<nums2.length){
                if(map.getOrDefault(nums1[i],0)>0){
                    list.add(nums1[i]);
                    map.put(nums1[i], map.get(nums1[i])-1);
                }
            }
            if(nums1.length>=nums2.length){
                if(map.getOrDefault(nums2[i],0)>0){
                    list.add(nums2[i]);
                    map.put(nums2[i], map.get(nums2[i])-1);
                }
            }
            
        }
        int []arr=new int[list.size()];
        for(int i=0;i<list.size();i++){
            arr[i]=list.get(i);
        }
        return arr;
    }
}