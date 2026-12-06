class Solution {
    public int[] productExceptSelf(int[] nums) {
        int left[]=new int[nums.length];
        int right[]=new int[nums.length];
        int ans[]=new int[nums.length];
        //there will be no int on left hand side of 0 index so assigning 1
        left[0]=1;
        for(int i=1;i<nums.length;i++){
            left[i]=left[i-1]*nums[i-1];
        }
        //same for the right hand side
        right[nums.length-1]=1;
        for(int i=nums.length-2;i>-1;i--){
            right[i]=right[i+1]*nums[i+1];
        }
        
        for(int i=0;i<nums.length;i++){
            ans[i]=left[i]*right[i];
        }
    return ans;
    }
}  
