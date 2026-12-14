public class Nqueen2 { 

// Find The Number Of Ways To Solve N-Queens

    public static boolean isSafe(char board[][], int row, int col){ 
        // Virtacally up 
        for(int i=row-1; i>=0; i--){
            if(board[i][col] == 'Q'){
                return false;
            }
         }
        
        // Diagonaly left up
        for(int i=row-1,j=col-1; i>=0 && j>=0; i--,j--) {
            if(board[i][j] == 'Q'){
                return false;
            }
        }

        // Diagonaly right up
        for(int i=row-1,j=col+1; i>=0 && j<board.length; i--,j++){
            if(board[i][j] == 'Q'){
                return false;
            }
        }
        return true;
    }
    public static void nqueens(char board[][], int row) {
        if(row == board.length){
            // printBoard(board); // for Print Possible Chessboard
            count++; // For Count The Total Number Of Solution 
            return;
        } 
        for(int j=0; j<board.length; j++){ 
            if(isSafe(board,row,j)){

                board[row][j] = 'Q';
                nqueens(board, row + 1); // Function Call
                board[row][j] = 'X'; // BackTracking step
            }
            
        }
    } 

    public static void printBoard(char board [][]){
        System.out.println("__________ChessBoard__________");
        for(int i=0; i<board.length; i++) {
            for(int j=0; j<board.length; j++){
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    } 
    static int count = 0;
    public static void main(String args[]) {
        int n = 5;
        char board[][] = new char[n][n];
        // Initialize the board with empty spaces
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = 'X';
            }
        } 

        nqueens(board,0);
        System.out.println("The Total Number Of Way's Is = " +count);
       
    }
}