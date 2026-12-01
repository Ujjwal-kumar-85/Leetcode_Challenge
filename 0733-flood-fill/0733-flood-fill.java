class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m = image.length;
        int n = image[0].length;
        int og = image[sr][sc];
        if(color == og) return image;

        dfs(image, sr, sc, color, og);

        return image;
    }
    void dfs(int[][] image, int sr, int sc, int color, int og){
        int m = image.length;
        int n = image[0].length;

        if (sr < 0 || sc < 0 || sr >= m || sc >= n || image[sr][sc] != og)
            return;
        
        image[sr][sc] = color;

        dfs(image, sr + 1, sc, color, og);
        dfs(image, sr - 1, sc, color, og);
        dfs(image, sr, sc + 1, color, og);
        dfs(image, sr, sc - 1, color, og);
    }
}