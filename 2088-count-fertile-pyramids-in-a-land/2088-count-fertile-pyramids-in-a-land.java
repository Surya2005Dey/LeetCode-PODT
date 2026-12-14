class Solution {
    public int countPyramids(int[][] grid) {
        int res=countGrid(grid);
        int rows = grid.length;

        int[][] reversed = new int[rows][];
        for(int i=0;i<rows;i++){
            reversed[i]=grid[rows-1-i];
        }

        res+=countGrid(reversed);
        return res;
    }
    public int countGrid(int[][] org){
    int rows=org.length;
    int cols=org[0].length;

    int[][] grid= new int[rows][];
    for(int i=0;i<rows;i++){
        grid[i]=org[i].clone();
    }

    int result=0;
    for(int i=1;i<rows;i++){
        for(int j=1;j<cols-1;j++){
            if(grid[i][j]==1 && grid[i-1][j]>=1){
                grid[i][j]= Math.min(grid[i-1][j-1], grid[i-1][j+1])+1;
                result+=grid[i][j]-1;
            }
        }
    }
    return result;
    }
}
//Done