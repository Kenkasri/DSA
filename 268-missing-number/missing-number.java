class Solution {
    public int missingNumber(int[] nums) {
          int[] freqarr = new int[nums.length + 1];

        for (int i = 0; i < nums.length; i++) {
            freqarr[nums[i]]++;
        }

        for (int i = 0; i < freqarr.length; i++) {
            if (freqarr[i] == 0) {
                return i;
            }
        }

        return -1;      
    }
}