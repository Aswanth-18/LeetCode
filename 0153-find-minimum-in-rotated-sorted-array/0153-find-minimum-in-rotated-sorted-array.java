class Solution {
    public int findMin(int[] nums) {
        // for (int i = 0; i < nums.length - 1; i++) {

        //     if (nums[i] < nums[i + 1])
        //         continue;
        //     else if (nums[i] > nums[i + 1])
        //         return nums[i + 1];

        // }
        // return nums[0];

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            if (nums[left] <= nums[right])
                return nums[left];

            int mid = left + (right - left) / 2;

            if (mid>0 && nums[mid] < nums[mid - 1])
                return nums[mid];

            if (nums[left] > nums[mid])
                right = mid - 1;
            else
                left = mid + 1;
        }
        return nums[left];
    }
}