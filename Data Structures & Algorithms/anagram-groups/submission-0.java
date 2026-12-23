class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, ArrayList<String>> maps = new HashMap<>();
        for (String str : strs) {
            char[] chs = str.toCharArray();
            Arrays.sort(chs);
            String temp = String.valueOf(chs);

            if (!maps.containsKey(temp)) {
                maps.put(temp, new ArrayList<>());
            }
            maps.get(temp).add(str);
        }
        return new ArrayList<>(maps.values());
    }
}
