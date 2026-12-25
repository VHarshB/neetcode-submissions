class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        //for thislets check if the stirng is not empty
        
        if(strs.length ==  0 || strs == null){
            return new ArrayList<>();
        }

        //now lets create hasmaap, that will have each strring gerneartreated as keep adn sublist of list that has same string id

        HashMap<String, List<String>> map = new HashMap<>();

        

        // now lets loop through each substring int eh array adn give them each gernaterad adn place them in map

        for (String s: strs){

            int[] count = new int[26];
            for (char c : s.toCharArray()){
                count[c -'a']++;
            }
            String key = Arrays.toString(count);

            if (!map.containsKey(key) ){
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(s);

            // tehn we return  like all the key in each array, adn make it one array,dont know how

        }

        return new ArrayList<>(map.values());
    }
}
