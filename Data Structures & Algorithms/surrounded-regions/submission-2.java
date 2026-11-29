class Solution {
    public void solve(char[][] board) {
        int rows = board.length;
        int cols = board[0].length;

        Deque<int[]> queue = new ArrayDeque<>();

        for (int r=0; r<rows; r++) {
            markIfO(board, queue, r, 0);
            markIfO(board, queue, r, cols-1);
        }

        for (int c=0; c<cols; c++) {
            markIfO(board, queue, 0, c);
            markIfO(board, queue, rows-1, c);
        }

        int[] directionX = {1, -1, 0, 0};
        int[] directionY = {0, 0, 1, -1};

        while (!queue.isEmpty()) {
            int[] cur = queue.pollFirst();

            for (int i=0; i<4; i++) {
                int newR = cur[0] + directionX[i];
                int newC = cur[1] + directionY[i];

                if (newR < 0 || newR >= rows || newC < 0 || newC >= cols || board[newR][newC] != 'O') {
                    continue;
                }

                queue.addLast(new int[]{newR, newC});
                board[newR][newC] = 'S';
            }
        }

        for (int r=0; r<rows; r++) {
            for (int c=0; c<cols; c++) {
                if (board[r][c] == 'O') {
                    board[r][c] = 'X';
                } else if (board[r][c] == 'S') {
                    board[r][c] = 'O';
                }
            }
        }
    }

    private void markIfO(char[][] board, Deque<int[]> queue, int r, int c) {
        if (board[r][c] == 'O') {
            queue.addLast(new int[]{r, c});
            board[r][c] = 'S';
        }
    }
}
