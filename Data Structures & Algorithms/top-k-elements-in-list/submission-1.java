class Solution {
    public int[] topKFrequent(int[] nums, int k) {
     HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
     for (int i=0; i < nums.length; i++){
        if (map.containsKey(nums[i])){
            int val = map.get(nums[i]);
            map.put(nums[i], ++val);
        }
        else{
            map.put(nums[i], 1);
        }
     }
     ArrayList<Integer> arr = new ArrayList<Integer>();
     for (Integer value : map.values()) {
        arr.add(value);
     }
     int[] result = new int[k]; 
     Collections.sort(arr, Collections.reverseOrder());
     int i=0;
     while(i < k){
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (Objects.equals(arr.get(i), entry.getValue())) {
                boolean alreadyInserted = false;

                for (int j = 0; j < i; j++) {
                    if (result[j] == entry.getKey()) {
                        alreadyInserted = true;
                        break;
                    }
                }

                if (!alreadyInserted) {
                    result[i] = entry.getKey();
                    break;
                }
            }
    }
        i++;
     }
     return result;
    }
    
}
