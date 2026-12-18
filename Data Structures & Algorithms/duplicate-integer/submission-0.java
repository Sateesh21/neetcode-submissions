class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer, Integer> maps = new HashMap<>();

        for (int i=0; i<nums.length; i++){
            maps.put(nums[i], maps.getOrDefault(nums[i], 0) +1);
        }
        boolean Res = false;
        for (int map : maps.keySet()){
            int val = maps.get(map);

            if (val >= 2){
                Res = true;
                break;
            }
        }
        return Res;
    }
}