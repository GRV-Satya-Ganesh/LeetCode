class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int originalColor = image[sr][sc];
        if (originalColor == color) return image;
        
        solver(image, color, sr, sc, originalColor);
        return image;
    }

    private void solver(int[][] image, int color, int i, int j, int originalColor){
        int m = image.length;
        int n = image[0].length;

        image[i][j] = color;

        if((i-1) >= 0 && image[i-1][j] == originalColor) solver(image, color, i-1, j, originalColor); // top element
        if((j-1) >= 0 && image[i][j-1] == originalColor) solver(image, color, i, j-1, originalColor); // left element
        if((j+1) < n && image[i][j+1] == originalColor) solver(image, color, i, j+1, originalColor); // right element
        if((i+1) < m && image[i+1][j] == originalColor) solver(image, color, i+1, j, originalColor); // bottom element
        
        return;
    }
}