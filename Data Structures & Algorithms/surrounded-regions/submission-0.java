class Solution {
    public void solve(char[][] board) {
        int rows = board.length;
        int cols = board[0].length;

        boolean[][] safe = new boolean[rows][cols];
        Deque<int[]> queue = new ArrayDeque<>();

        for (int r=0; r<rows; r++) {
            if (board[r][0] == 'O') {
                queue.addLast(new int[]{r, 0});
                safe[r][0] = true;
            }

            if (board[r][cols-1] == 'O') {
                queue.addLast(new int[]{r, cols-1});
                safe[r][cols-1] = true;
            }
        }

        for (int c=0; c<cols; c++) {
            if (board[0][c] == 'O') {
                queue.addLast(new int[]{0, c});
                safe[0][c] = true;
            }

            if (board[rows-1][c] == 'O') {
                queue.addLast(new int[]{rows-1, c});
                safe[rows-1][c] = true;
            }
        }

        int[] directionX = {1, -1, 0, 0};
        int[] directionY = {0, 0, 1, -1};

        while (!queue.isEmpty()) {
            int[] cur = queue.pollFirst();

            for (int i=0; i<4; i++) {
                int newR = cur[0] + directionX[i];
                int newC = cur[1] + directionY[i];

                if (newR < 0 || newR >= rows || newC < 0 || newC >= cols || safe[newR][newC] || board[newR][newC] == 'X') {
                    continue;
                }

                queue.addLast(new int[]{newR, newC});
                safe[newR][newC] = true;
            }
        }

        for (int r=0; r<rows; r++) {
            for (int c=0; c<cols; c++) {
                if (board[r][c] == 'O' && !safe[r][c]) {
                    board[r][c] = 'X';
                }
            }
        }
    }
}
