class Solution {
    //1,1,0
    //1,1,0
    //0,0,1
    public int findCircleNum(int[][] isConnected) {
        Set<Integer> visited = new HashSet<>();
        int provinces = 0;

        for(int i=0; i<isConnected.length; i++) {
            if(!visited.contains(i)) {
                dfs( isConnected,i, visited);
                provinces++;
            }
        }
        return provinces;
    }

    private void dfs(int[][] grid, int city, Set<Integer> visited) {
        visited.add(city);
        for(int cur=0;cur<grid[city].length; cur++) {
            int connected = grid[city][cur];
            if(connected ==1 && !visited.contains(cur)) {
                dfs(grid, cur, visited);
            }
        }
    }
}