class Solution {

    public String encode(List<String> strs) {

        if(strs.isEmpty()){
            return Character.toString((char) 258);
        }
  

        StringBuilder sb = new StringBuilder();
        String seperate = Character.toString((char) 257);

        //first we intitita a string builder?
        // then we run a loop so we can patch each srting i dont know whot o tdo that
        //adn then yeah return thant

        for(String s : strs){
            
            sb.append(s);
            sb.append(seperate);
        }
        sb.deleteCharAt(sb.length() - 1);

        return sb.toString();

    }

    public List<String> decode(String str) {
        
        if(str.equals(Character.toString((char)258))){
            return new ArrayList<>();
        }
        String seperate = Character.toString((char) 257);

        return Arrays.asList(str.split(seperate, -1));
 


        //we check some thing an then decode it

    }
}
