class Solution {
    public int singleNumber(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int n:nums){
            map.put(n,map.getOrDefault(n,0)+1);
        }
        int temp=0;
        for(Map.Entry<Integer,Integer> entry:map.entrySet())
        {
            int value=entry.getValue();
            int key=entry.getKey();
            if(value==1){
                temp=key;
            }
        }
        return temp;
    }
}
