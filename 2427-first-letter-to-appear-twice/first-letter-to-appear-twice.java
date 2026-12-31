class Solution {
    public char repeatedCharacter(String s) {
        Set<Character>set = new HashSet<>();
        char c = ' ';
        for(int i =0;i<s.length();i++){
           if(set.contains(s.charAt(i))){
            c = s.charAt(i);
            break;
           }
           set.add(s.charAt(i));
        }
        return c;
    }
}