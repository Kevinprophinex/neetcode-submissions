class Solution {
    public boolean isAnagram(String s, String t) {
        int len1 = s.length();
        int len2 = t.length();
        if(len1 == len2){

            HashMap<Character, Integer> maps = new HashMap<>();
            HashMap<Character, Integer> mapt = new HashMap<>();

            for(int i = 0; i<len1; i++){
                char c = s.charAt(i);
                if(maps.containsKey(c)){
                    maps.put(c,maps.get(c)+1);
                }
                else{
                    maps.put(c, 1);
                }
            }
            for(int i = 0; i<len2; i++){
                char c = t.charAt(i);
                if(mapt.containsKey(c)){
                    mapt.put(c,mapt.get(c)+1);
                }
                else{
                    mapt.put(c, 1);
                }
            }
            return maps.equals(mapt);
        }
        else{
            return false;
        }
    }
}
