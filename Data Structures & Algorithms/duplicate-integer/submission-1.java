class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer, Integer> maps = new HashMap<>();
        for (int i=0; i<nums.length; i++){
            maps.put(nums[i], maps.getOrDefault(nums[i], 0)+1);
        }

        for (int map : maps.keySet()){
            if (maps.get(map) >= 2){
                return true;
            }
        }
        return false;
    }
}