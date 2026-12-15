class Solution {
  public boolean isVowel(char c) {
    if(c == 'a' || c == 'e' || c == 'i' ||
       c == 'o' || c == 'u' ||
       c == 'A' || c == 'E' || c == 'I' ||
       c == 'O' || c == 'U') {
        return true;
    }
    return false;
}
 public String reverseVowels(String s) {
       
        char[]c = s.toCharArray();
        int left = 0;
        int right = c.length-1;

        while(left<right){
          
          while(left<right && (!isVowel(c[left]))){
            left++;
          }
          while(right>left && (!isVowel(c[right]))){
            right--;
          }
          char temp = c[left];
          c[left] = c[right];
          c[right] = temp;
           left++;
                right--;
        }
        return new String(c);
    }
}