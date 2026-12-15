class Solution {
  public boolean isVowel(char c){
    if(c=='a'||c=='A'||c=='e'||c=='E'||c=='i'||c=='I'||c=='o'||c=='O'||c=='u'||c=='U'){
      return true;
    }
    return false;
  }
    public boolean halvesAreAlike(String s) {
        int i = 0;
        int j =s.length()/2;
        int count1 = 0;
        int count2 = 0;
       while(i<s.length()/2){
        if(isVowel(s.charAt(i))){
          count1++;
        }
        i++;
       }  
       while(j<s.length()){
        if(isVowel(s.charAt(j))){
          count2++;
        }
        j++;
       }
       return count1==count2?true:false;    
    }
}