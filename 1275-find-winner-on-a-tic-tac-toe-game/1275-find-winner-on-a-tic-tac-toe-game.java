class Solution {
    public String tictactoe(int[][] moves) {
        char[][] board = new char[3][3];
        int n = moves.length;

        for (int i = 0; i < n; i++) {
            int r = moves[i][0];
            int c = moves[i][1];
            if (i % 2 == 0) {
                board[r][c] = 'X';
            } else {
                board[r][c] = 'O';
            }
        }
        if (winner('X', board)) return "A";
        if (winner('O', board)) return "B";
        else if(moves.length == 9) return "Draw";
        else return "Pending";
    }

    public boolean winner(char ch, char[][] board) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == ch && board[i][1] == ch && board[i][2] == ch)
                return true;
            else if (board[0][i] == ch && board[1][i] == ch && board[2][i] == ch)
                return true;
        }
        if (board[0][0] == ch && board[1][1] == ch && board[2][2] == ch)
            return true;
        if (board[0][2] == ch && board[1][1] == ch && board[2][0] == ch)
            return true;
        return false;
    }
}