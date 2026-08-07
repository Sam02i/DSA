class Solution {
    public boolean containsDuplicate(int[] nums) {

        Set<Integer> IntSet = new HashSet<>();

        for (int num : nums) {
            if (IntSet.contains(num)) {
                return true;
            }

            IntSet.add(num);
        }

        return false;
    }
}
