class Solution {
    private int [][] dirs = {{0,1}, {1,0}, {-1,0}, {0,-1}};

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        Queue<int []> q = new LinkedList<>();

        q.offer(new int [] {sr, sc, image[sr][sc]});

        while(!q.isEmpty()){
            int [] curr = q.poll();
            int x = curr[0];
            int y = curr[1];
            int oc = curr[2];

            if(image[x][y] == color) continue;

            image[x][y] = color;

            for(int [] d : dirs){
                int newX = x+d[0];
                int newY = y+d[1];

                if(newX >= 0 && newY >= 0 && newX < image.length && newY < image[0].length && image[newX][newY] == oc){
                    q.offer(new int [] {newX, newY, image[newX][newY]});
                }
            }
        }

        return image;
    }
}
