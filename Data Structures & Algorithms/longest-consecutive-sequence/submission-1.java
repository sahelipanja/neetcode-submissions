
public class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num); 
        }

        int count = 0;

        for (int num : set) {
           
            if (!set.contains(num - 1)) {
                int currentnum = num;
                int current = 1;

                
                while (set.contains(currentnum + 1)) {
                    currentnum += 1;
                    current += 1;
                }

                count = Math.max(count, current);
            }
        }

        return count;
    }
}
