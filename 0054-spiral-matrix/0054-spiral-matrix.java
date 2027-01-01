class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        int m = matrix.length;
        int n = matrix[0].length;

        int top = 0;
        int bottom = m-1;
        int left = 0;
        int right = n-1;

        while(top <= bottom && left <= right){
            // traversing top row -> left to right
            for(int i = left; i <= right; i++) result.add(matrix[top][i]);
            top++; // incrementing top after traversing

            // traversing right column -> top to bottom
            for(int i = top; i <= bottom; i++) result.add(matrix[i][right]);
            right--; // decrementing right

            if(top > bottom) break;

            // traversing bottom row -> right to left
            for(int i = right; i >= left; i--) result.add(matrix[bottom][i]);
            bottom--; // decrementing bottom

            if(left > right) break;

            // traversing left coloumn -> bottom to top
            for(int i = bottom; i >= top; i--) result.add(matrix[i][left]);
            left++; // incrementing left
        }

        return result;
    }
}