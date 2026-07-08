class Solution {
    public int longestConsecutive(int[] nums) {
        int res = 0;
        Set<Integer> numSet = new HashSet<>();

        for (int num : nums) {
            numSet.add(num);
        }

        for (int num : numSet) {
            int n = 1;
            if (!numSet.contains(num-1)) {
                
                while (numSet.contains(num+n)) {
                    n++;
                }
            }

            if (n > res) {
                res = n;
            }
        }
        
        return res;
    }
}
