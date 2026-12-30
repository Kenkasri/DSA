class Solution {
    public List<Integer> luckyNumbers (int[][] matrix) {
       List<Integer>rowmin = new ArrayList<>();
       int m = matrix.length;
       int n = matrix[0].length;
       for(int i = 0;i<m;i++){
        int min = Integer.MAX_VALUE;
        for(int j = 0;j<n;j++){
          min = Math.min(min,matrix[i][j]);
        }
        rowmin.add(min);
       }
       List<Integer>colmax = new ArrayList<>();
       for(int i = 0;i<n;i++){
        int max = Integer.MIN_VALUE;
        for(int j = 0;j<m;j++){
          max = Math.max(max,matrix[j][i]);
        }
        colmax.add(max);
       }
       List<Integer>luky = new ArrayList<>();
      for(int i = 0;i<m;i++){
    for(int j = 0;j<n;j++){
        if(rowmin.get(i).equals(colmax.get(j))){
            luky.add(rowmin.get(i));
        }
    }
}
       return luky;
    }
}