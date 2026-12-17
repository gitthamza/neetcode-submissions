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
        int[] result = new int[k];
        int index = 0;
        for (int i=freq.size()-1; i >0 && index < k; i--){
            for (int n : freq.get(i)){
                result[index] = n;
                index++;
                if (index == k){
                    return result;
                }
            }
        }
        return result;
    }
}
