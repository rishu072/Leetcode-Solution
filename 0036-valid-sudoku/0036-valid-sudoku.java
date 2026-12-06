class Solution {
    public boolean isValidSudoku(char[][] board) {

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {

                if (board[i][j] == '.') {
                    continue;
                }

                char digit = board[i][j];

                // Check row
                for (int k = 0; k < 9; k++) {
                    if (k != j && board[i][k] == digit) {
                        return false;
                    }
                }

                // Check column
                for (int k = 0; k < 9; k++) {
                    if (k != i && board[k][j] == digit) {
                        return false;
                    }
                }

                // Check 3x3 box
                int sr = (i / 3) * 3;
                int sc = (j / 3) * 3;

                for (int r = sr; r < sr + 3; r++) {
                    for (int c = sc; c < sc + 3; c++) {

                        if ((r != i || c != j) &&
                            board[r][c] == digit) {
                            return false;
                        }
                    }
                }
            }
        }

        return true;
    }
}
