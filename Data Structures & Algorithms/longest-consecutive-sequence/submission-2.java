class Solution {
    public int longestConsecutive(int[] nums) {

        if(nums == null || nums.length == 0){
            return 0;
        }

        HashSet<Integer> data = new HashSet<>();

        for (int num : nums){
            data.add(num);
        }

        int longestsub = 1;
        
        for (int i = 0; i < data.size(); i++){
            if(!data.contains(i-1)){
                continue;
            }

            longestsub = longestsub+1;
        }

        return longestsub;
        
    }
}
