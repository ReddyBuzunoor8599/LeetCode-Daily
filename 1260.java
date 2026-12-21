class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        List<Integer> list2;
        List<List<Integer>> list=new ArrayList<>();

        List<Integer> list3=new ArrayList<>();
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                list3.add(grid[i][j]);
            }
        }
        for(int i=0;i<k;i++){
            list3.add(0,list3.get(list3.size()-1));
            list3.remove(list3.size()-1);
        }
        int count=0;
        for(int i=0;i<grid.length;i++){ list2= new ArrayList<>();
            for(int j=0;j<grid[0].length;j++){      
                list2.add(list3.get(count));
                count+=1;
            }
            list.add(list2);
        }
        return list;
    }
}