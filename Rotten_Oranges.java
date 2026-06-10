class Solution {
    public int orangesRotting(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        Queue<int[]> q=new LinkedList<>();
        int total=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
             if(grid[i][j]!=0)total++;
             if(grid[i][j]==2) q.add(new int[]{i,j});
            }
        }
        int[] dx = {0, 0, 1, -1};
        int[] dy = {1, -1, 0, 0};
        int days=0;
        int count=0;

        while(!q.isEmpty()){
            int k=q.size();
            count+=k;
           
            for(int i=0;i<k;i++){
                 int arr[]=q.poll();
                for(int j=0;j<4;j++){
                    int nx=arr[0]+dx[j];
                    int ny=arr[1]+dy[j];
                    if(nx<0 || nx>=n || ny<0 || ny>=m || grid[nx][ny]!=1)
                    continue;

                    q.add(new int[]{nx,ny});
                    grid[nx][ny]=2;

                }
            }
            if(!q.isEmpty())days++;

        }
        return count==total?days:-1;
    }
}