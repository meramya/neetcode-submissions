class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
			HashMap<String, ArrayList<String>> map = new HashMap<>();

        for (String str : strs) {

            int[] freq = new int[26];
            for (char c : str.toCharArray()) {
                freq[c - 'a']++;
            }

            StringBuilder sb = new StringBuilder();
            for (int count : freq) {
                sb.append('#').append(count);
            }
            String key = sb.toString();

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }
        List<List<String>> result = new ArrayList<>();
        map.forEach((k, v) -> result.add(new ArrayList<>(v)));

        return result;

    }
}
