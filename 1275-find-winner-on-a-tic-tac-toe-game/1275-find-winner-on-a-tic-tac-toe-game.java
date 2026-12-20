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

// class Solution {
//     public String tictactoe(int[][] moves) {
//         int[] rows = new int[3];
//         int[] cols = new int[3];
//         int diag1 = 0;
//         int diag2 = 0;
        
//         // Player A is +1, Player B is -1
//         int player = 1;
        
//         for (int[] move : moves) {
//             int r = move[0];
//             int c = move[1];
            
//             rows[r] += player;
//             cols[c] += player;
            
//             if (r == c) {
//                 diag1 += player;
//             }
//             if (r + c == 2) {
//                 diag2 += player;
//             }
            
//             // Check if the current move completed a line of 3
//             if (Math.abs(rows[r]) == 3 || Math.abs(cols[c]) == 3 || 
//                 Math.abs(diag1) == 3 || Math.abs(diag2) == 3) {
//                 return player == 1 ? "A" : "B";
//             }
            
//             // Switch turns
//             player *= -1;
//         }
        
//         return moves.length == 9 ? "Draw" : "Pending";
//     }
// }