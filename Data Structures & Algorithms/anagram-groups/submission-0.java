class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<String, List<String>>();
        List<List<String>> result = new ArrayList<>();
        for (int i=0; i < strs.length; i++){
            int[] count = new int[26];
            Arrays.fill(count,0);
            String s = strs[i];
            for (int j=0; j < s.length(); j++){
                count[strs[i].charAt(j) - 'a']++;
            }
            String key = Arrays.toString(count);
            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(s);
        }
        result.addAll(map.values());
        return result;
    }
}






