class Solution {
    public boolean hasDuplicate(int[] nums) {
    Set<Integer> seen = new HashSet<>();
        
        for (int num : nums) {
            // seen.add() returns false if the element is already in the set
            if (seen.add(num) == false) {
                return true;
            }
        }
        
        return false;
}
}