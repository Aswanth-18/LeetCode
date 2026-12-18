class Solution {
    public int[] findDiagonalOrder(int[][] mat) {
        int row = mat.length;
        int col = mat[0].length;
        int dir = 1;
        int ans[] = new int[row * col];
        int rows = 0;
        int cols = 0;

        for (int i = 0; i < row * col; i++) {

            ans[i] = mat[rows][cols];
            if (dir == 1) {
                if (cols == col - 1) {
                    rows++;
                    dir = -1;
                } else if (rows == 0) {
                    cols++;
                    dir = -1;
                } else {
                    rows--;
                    cols++;
                }
            } else {
                if (rows == row - 1) {
                    cols++;
                    dir = 1;
                } else if (cols == 0) {
                    rows++;
                    dir = 1;
                } else {
                    cols--;
                    rows++;
                }
            }
        }
        return ans;
    }
}