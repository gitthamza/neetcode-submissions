class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        for (int i=0; i < nums.length; i++){
            map.put(nums[i], i);
        }
        for (int i=0; i < nums.length; i++){
            int curr = target - nums[i];
            if(map.containsKey(curr) && i != map.get(curr)){
                return (i <= map.get(curr) ? new int[]{i, map.get(curr)} : new int[]{map.get(curr), i});
            }
        }
        return new int[0];
    }
}
