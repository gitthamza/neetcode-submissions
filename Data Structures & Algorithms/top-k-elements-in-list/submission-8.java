class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        for (int i=0; i < nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }
        ArrayList<ArrayList<Integer>> freq = new ArrayList<>(nums.length+1);
        for (int i = 0; i <= nums.length; i++) {
            freq.add(new ArrayList<>());
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()){
            freq.get(entry.getValue()).add(entry.getKey());
        }
        ArrayList<Integer> result = new ArrayList<Integer>(k);
        for (int i=freq.size()-1; i >=0 && result.size() < k; i--){
            for (int j=0; j < freq.get(i).size() && result.size() < k; j++){
                result.add(freq.get(i).get(j));
            }
        }
        return result.stream().mapToInt(Integer::intValue).toArray();
    }
}
