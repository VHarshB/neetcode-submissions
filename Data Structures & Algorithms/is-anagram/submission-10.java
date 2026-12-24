class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }

        int[] count = new int[26];

        //then we loop thorung on each char in the strin

        for (char c: s.toCharArray()){

            count[c- 'a']++;
        }

        for (char c: t.toCharArray()){

            count[c- 'a']--;
        }

        for (int res : count){
            if (res != 0){
                return false;
            }
        }
            // this way in new loop new arrya is created with 0 so no need to ntitlize

            // string to cahr ()

            // /somethign like this
            // adn then substrac tcharracter form th et  in it

            // adn then we checek count if it not equals to 0 we return false or true
return true;
        
    }
        

}