class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;

        //i,j -> j, n-1-i

        for(int i = 0 ; i < n ; i++){
            for(int j = i+1 ; j < n ; j++){
                int x = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = x;  
            }
        }

        for(int i = 0 ; i < n ; i++){
            int left = 0;
            int right = n-1;
            while(right > left){
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;
                left++;
                right--;
            }
        }


    }
}
