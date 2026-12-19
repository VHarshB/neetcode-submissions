class Solution {

    public String encode(List<String> strs) {

        if (strs.isEmpty()){
            return Character.toString((char) 258);
        }

        String seperate = Character.toString((char) 257);

        StringBuilder sb = new StringBuilder();

        for (String s: strs){
            sb.append(s);
            sb.append(seperate);
        }

        sb.deleteCharAt(sb.length() - 1);

        return sb.toString();


    }

    public List<String> decode(String str) {

        // adn here i do something to bring it back adn then reutn the array sting li
        if (str.equals(Character.toString((char) 258))) {
            // Gives back a brand new empty list []
            return new ArrayList<>();
        }

        String separate = Character.toString((char) 257);

        return Arrays.asList(str.split(separate, -1));

    }
}
