class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anaMap = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);

            anaMap.putIfAbsent(sorted, new ArrayList<>());
            anaMap.get(sorted).add(strs[i]);
        }

        return new ArrayList<>(anaMap.values());
    }
}
