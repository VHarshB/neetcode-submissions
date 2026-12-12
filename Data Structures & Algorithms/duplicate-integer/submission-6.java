class Solution {
    public boolean hasDuplicate(int[] nums) {


        HashSet<Integer> set = new HashSet<>();

        //initialzie heashset

        for (int num: nums){

            if(set.contains(num)){
                return true;
            }
            
                set.add(num);
            

        }

        return false;

        // loop 

        // if contains
        // return ture 

        // if not just add 

        // or false
        
    }
}