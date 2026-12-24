class Solution {
    public boolean hasDuplicate(int[] nums) {

        HashSet<Integer> no_dup = new HashSet<>();

        for(int num: nums){
            if (no_dup.contains(num)){
                return true;
            }
            no_dup.add(num);
        }

        return false;
        
    }
}