class Solution {
    public boolean isAnagram(String s, String t) {
       HashMap<Character, Integer> mapper=new HashMap<>();
       HashMap<Character, Integer> mapper2=new HashMap<>();
       if(s.length()!=t.length()){
        return false;
       }
       for(int i=0;i<s.length();i++){
        mapper.put(s.charAt(i),mapper.getOrDefault(s.charAt(i), 0) + 1);
         mapper2.put(t.charAt(i),mapper2.getOrDefault(t.charAt(i),0)+1);
       }
       return mapper.equals(mapper2);
    }
}
