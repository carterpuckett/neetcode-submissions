class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        
        int[] output = new int[n];
        int[] prefixProducts = new int[n];
        int[] suffixProducts = new int[n];

        prefixProducts[0] = 1;
        suffixProducts[n-1] = 1;

        for (int i = 1; i < n; i++) {
            prefixProducts[i] = nums[i-1] * prefixProducts[i-1];
        }

        for (int i = n-2; i >= 0; i--) {
            suffixProducts[i] = nums[i+1] * suffixProducts[i+1];
        }

        for (int i = 0; i < n; i++) {
            output[i] = prefixProducts[i] * suffixProducts[i];
        }

        return output;
    }
}  
