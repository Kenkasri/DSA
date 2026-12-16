 class Solution {
 public boolean isVowel(char c){
    if(c=='a'||c=='A'||c=='e'||c=='E'||c=='i'||c=='I'||c=='o'||c=='O'||c=='u'||c=='U'){
      return true;
    }
    return false;
  }
 public String reverseVowels(String s) {
  char[]c = s.toCharArray();
       int i = 0;
       int j = c.length-1;
       while(i<j){
           if(i<j&&(!isVowel(c[i]))){
            i++;
           }else if(i<j&&(!isVowel(c[j]))){
            j--;
           }else{
           char temp = c[i];
           c[i] = c[j];
           c[j] = temp;
           i++;
           j--;
           }
       }

       return new String(c);
       
    }
 }
    