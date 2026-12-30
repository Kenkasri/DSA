class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        
      List<Integer>row = new ArrayList<>();
          
      List<Integer>col = new ArrayList<>();
      int m = matrix.length;
      int n = matrix[0].length;

      for(int i = 0;i<m;i++){
        int min = Integer.MAX_VALUE;
        for(int j = 0;j<n;j++){
            min = Math.min(min,matrix[i][j]);
        }
        row.add(min);
      }  

      for(int i = 0;i<n;i++){
        int max = Integer.MIN_VALUE;
        for(int j = 0;j<m;j++){
          max = Math.max(max,matrix[j][i]);
        }
        col.add(max);
      }
     List<Integer>list = new ArrayList<>();

          for(int i = 0;i<m;i++){
            for(int j = 0;j<n;j++){
              if(row.get(i).equals(col.get(j))){
                list.add(row.get(i));
              }
            }
          }

    
       
        return list;


    }
}