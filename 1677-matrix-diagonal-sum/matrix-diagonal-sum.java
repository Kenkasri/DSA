class Solution {
    public int diagonalSum(int[][] mat) {
      int p = 0;
      int n = mat.length;
      for(int i = 0;i<n;i++){
        for(int j = 0;j<n;j++){
          if(i==j||j==n-1-i){
            p += mat[i][j];
          }
        }
      }
      return p;
    }
}