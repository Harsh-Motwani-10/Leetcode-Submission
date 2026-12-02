class Solution {
    public int[][] generateMatrix(int n) {
       int[][] matrix = new int [n][n];
       int minr =0, maxr= n-1, minc= 0, maxc = n-1;
       int x=1;
       
     while(minr<=maxr && minc<=maxc && x<=n*n){
        for(int j=minc; j<=maxc; j++){
            matrix[minr][j] = x++;
        }
        minr++;
        if(minr>maxr || minc>maxc) break;
        for(int i=minr; i<=maxr; i++){
            matrix[i][maxc] = x++;
        }
        maxc--;
         if(minr>maxr || minc>maxc) break;
        for(int j=maxc; j>=minc; j--){
            matrix[maxr][j] = x++;
        }
        maxr--;
         if(minr>maxr || minc>maxc) break;
        for(int i=maxr; i>=minr; i--){
            matrix[i][minc] = x++;
        }
        minc++;
     }
     return matrix; 
    }
}