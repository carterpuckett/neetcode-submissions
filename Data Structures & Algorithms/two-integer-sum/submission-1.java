class Solution {
    public int[] twoSum(int[] nums, int target) {
        //Key: num; Val: index in nums
        Map<Integer, Integer> seen = new HashMap<>();
        int[] indices = new int[2];

        for (int i = 0; i < nums.length; i++) {
            if (seen.containsKey(target - nums[i])) {
                indices[0] = seen.get(target - nums[i]);
                indices[1] = i;
                return indices;
            } else {
                seen.put(nums[i], i);
            }
        }
        return null;
    }
}
