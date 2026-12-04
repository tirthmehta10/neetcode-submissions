class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap=new PriorityQueue<>(Collections.reverseOrder());
        for (int stone : stones) {
            maxHeap.add(stone);
        }
        while(maxHeap.size()>1){
            int a=maxHeap.poll();
            int b=maxHeap.poll();
            if(a!=b){
                maxHeap.add(a-b);
            }
        }
        if(maxHeap.isEmpty()){
            return 0;
        }
        else{
            return maxHeap.poll();
        }
    }
}
