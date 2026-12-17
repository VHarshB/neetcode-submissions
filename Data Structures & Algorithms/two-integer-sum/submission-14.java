class Solution {
    public int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> Map  = new HashMap<>();

        for (int i = 0;  i < nums.length; i++){

            int balance =  target - nums[i];

            if(Map.containsKey(balance)) {
            return new int[]{Map.get(balance), i};
            }

            Map.put(nums[i], i);
        }

        return new int[] {};
        
    }
}
