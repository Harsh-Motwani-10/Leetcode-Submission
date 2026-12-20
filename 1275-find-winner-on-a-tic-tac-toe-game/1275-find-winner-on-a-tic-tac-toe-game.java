class Solution {
    public String tictactoe(int[][] moves) {
        int[] rows = new int[3];
        int[] cols = new int[3];
        int diag1 = 0;
        int diag2 = 0;
        
        // Player A is +1, Player B is -1
        int player = 1;
        
        for (int[] move : moves) {
            int r = move[0];
            int c = move[1];
            
            rows[r] += player;
            cols[c] += player;
            
            if (r == c) {
                diag1 += player;
            }
            if (r + c == 2) {
                diag2 += player;
            }
            
            // Check if the current move completed a line of 3
            if (Math.abs(rows[r]) == 3 || Math.abs(cols[c]) == 3 || 
                Math.abs(diag1) == 3 || Math.abs(diag2) == 3) {
                return player == 1 ? "A" : "B";
            }
            
            // Switch turns
            player *= -1;
        }
        
        return moves.length == 9 ? "Draw" : "Pending";
    }
}