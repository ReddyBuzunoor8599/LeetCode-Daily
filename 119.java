class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row=new ArrayList<Integer>();
        long val=1;
        row.add((int)val);
        for(int i=1;i<=rowIndex;i++){
            val=val*(rowIndex-i+1)/i;
            row.add((int)val);
        }
        return row;
    }
}
