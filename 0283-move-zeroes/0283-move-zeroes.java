class Solution {
    public void moveZeroes(int[] nums) {
        // method01
        // int left = 0;
        // for (int right = 0; right < nums.length; right++) {
        //     if (nums[right] != 0) {
        //         int temp = nums[right];
        //         nums[right] = nums[left];
        //         // or directly nums[right]=0
        //         nums[left] = temp;
        //         left++;
        //     }
        // }



        // method02
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[count] = nums[i];
                count++;
            }
        }
        while (count < nums.length) {
            nums[count] = 0;
            count++;
        }

    }
}