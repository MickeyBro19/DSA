class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int n = nums.length - 1;
        int start = -1;
        int min = nums[n];
        for (int i = n; i >= 0; i--) {
            if (nums[i] > min)
                start = i;
            else
                min = nums[i];
        }
        if (start == -1)
            return 0;
        int end = -1;
        int max = nums[0];
        for (int i = 0; i <= n; i++) {
            if (nums[i] < max)
                end = i;
            else
                max = nums[i];
        }
        if (end == -1)
            return 0;

        return end - start + 1;
    }
}