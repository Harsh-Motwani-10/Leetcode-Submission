class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        ArrayList<int[]> result = new ArrayList<>();

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(land[i][j]==1){
                    int startRow = i;
                    int startCol = j;
                    int endRow = i;
                    int endCol = j;

                    while(endCol+1<n && land[startRow][endCol+1] == 1) 
                    endCol++;
                    while(endRow+1<m && land[endRow+1][startCol] == 1) 
                    endRow++;

                    result.add( new int[]{ startRow,startCol,endRow,endCol});

                    for(int a=startRow; a<=endRow; a++){
                        for(int b=startCol; b<=endCol; b++){
                            land[a][b]=0;
                        }
                    }
                }
            }
        }
        return result.toArray(new int[0][]);
    }
}