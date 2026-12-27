import java.util.*;

class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        Set<Integer> present = new HashSet<>();
        int min = nums[0];
        int max = nums[0];

        for (int num : nums) {
            present.add(num);
            min = Math.min(min, num);
            max = Math.max(max, num);
        }

        List<Integer> result = new ArrayList<>();

        for (int i = min + 1; i < max; i++) {
            if (!present.contains(i)) {
                result.add(i);
            }
        }

        return result;
    }
}