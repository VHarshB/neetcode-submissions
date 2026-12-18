class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        if(strs == null || strs.length == 0){
            return new ArrayList<>();
        }

        Map<String, List<String>> Map = new HashMap<>();
        
        for (String s : strs){
            int[] count = new int[26];

            for(char c : s.toCharArray()){
                count[c-'a']++;
            }

            StringBuilder sb = new Stringbuilder();
            for (int num: count){
                sb.append(num).append('#');
            }
            

            Map.putIfAbsent(sb.toString() , new ArrayList<>());
            Map.get(sb.toString()).add(s);


        }

        return new ArrayList<>(map.values());
    }
}
