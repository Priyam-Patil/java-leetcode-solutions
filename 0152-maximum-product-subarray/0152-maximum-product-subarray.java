
class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int max_Prod = Integer.MIN_VALUE;
        int prefix_Prod = 1;
        int sufix_Prod = 1;
        for (int i = 0; i < nums.length; i++) {
            if (prefix_Prod == 0) {
                prefix_Prod = 1;
            }
            if (sufix_Prod == 0) {
                sufix_Prod = 1;
            }
            prefix_Prod *= nums[i];
            sufix_Prod *= nums[n - 1 - i];
            max_Prod = Math.max(max_Prod, Math.max(prefix_Prod, sufix_Prod));
        }
        return max_Prod;
    }
}