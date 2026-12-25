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
        
        for (int number : data ){
            if(!data.contains(number)){
                continue;
            }

            longestsub++;
        }

        return longestsub;
        
    }
}
