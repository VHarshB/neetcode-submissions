class Solution {
    public int longestConsecutive(int[] nums) {

        if(nums == null || nums.length == 0){
            return 0;
        }

        HashSet<Integer> data = new HashSet<>();

        for (int num : nums){
            data.add(num);
        }

        int longestSub = 1;
        
        for (int number : data){
            if(data.contains(number-1)){
                continue;
            }
            else {
                int currentNum = number;
                int currentStreak = 1;

                while (data.contains(currentNum +1)){
                    currentNum++;
                    currentStreak++;
                }

                longestSub = Math.max(longestSub, currentStreak);


            }
        }

        return longestSub;
        
    }
}
