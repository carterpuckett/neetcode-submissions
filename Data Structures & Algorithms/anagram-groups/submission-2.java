class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anaMap = new HashMap<>();

        for (String str : strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);

            anaMap.putIfAbsent(sorted, new ArrayList<>());
            anaMap.get(sorted).add(str);
        }

        return new ArrayList<>(anaMap.values());
    }
}
