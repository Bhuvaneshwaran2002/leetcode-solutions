class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length, m = land[0].length;
        List<int[]> boundaries = new ArrayList<>();
        int groups = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (land[i][j] == 1) {
                    int[] corners = new int[] { Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE };
                    dfs(land, i, j, corners);
                    boundaries.add(corners);
                }
            }
        }
        return boundaries.toArray(new int[boundaries.size()][]);
    }
    public void dfs(int[][] land, int row, int col, int[] corners) {
        if (row < 0 || row == land.length || col < 0 || col == land[row].length || land[row][col] == 0) {
            return;
        }
        corners[0] = Math.min(row, corners[0]);
        corners[1] = Math.min(col, corners[1]);
        corners[2] = Math.max(row, corners[2]);
        corners[3] = Math.max(col, corners[3]);
        land[row][col] = 0;
        dfs(land, row - 1, col, corners);
        dfs(land, row, col + 1, corners);
        dfs(land, row + 1, col, corners);
        dfs(land, row, col - 1, corners);
    }
}