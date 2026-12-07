class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int n=nums.length;
        int end=-1;
        int max=nums[0];
        for(int i=0;i<n;i++){
            if(nums[i]<max) end=i;
            else max=nums[i];
        }
        if(end==-1) return 0;

        int start=n;
        int min=nums[n-1];
        for(int j=n-1;j>=0;j--){
            if(nums[j]>min) start=j;
            else min=nums[j];
        }
        if(start==n) return 0;
        return end-start+1;
    }
}