class Solution {
    public int removeDuplicates(int[] nums) {
        int l = 0;
        int m = 1;
        int r = nums.length - 1;

        while (m <= r) {
            if (nums[l] == nums[m]) {
                for (int i = m; i < r; i++) {
                    nums[i] = nums[i + 1];
                }

                nums[r] = 0;
                r--;
            } else {
                l++;
                m++;
            }
        }

        return r + 1;
    }
}