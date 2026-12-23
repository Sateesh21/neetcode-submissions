class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        int count = 0;

        for (int ind : set) {
            if (!set.contains(ind-1)) {
                int temp = 1;
                while (set.contains(ind+1)) {
                    temp += 1;
                    ind += 1;
                }
                count = Math.max(temp, count);
            } 
        }
        return count;
    }
}
