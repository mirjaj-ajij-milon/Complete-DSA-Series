 class knightTRP{ 
    static int N = 8; 

     static boolean useRecursion(int x, int y, int movei, int sol[][], int xMove[], int yMove[]){ 

        if(movei == N*N){ // If all the Moves are completed the retrun true
            return true;
        }
        int next_x, next_y;
        for(int k=0; k<sol.length; k++){
            next_x = x + xMove[k];
            next_y = y + yMove[k];
            if(isSafe(next_x, next_y, sol)){ //Check if next move is safe or not
                sol[next_x][next_y] = movei;
            }
            if(useRecursion(next_x, next_y, movei+1, sol, xMove, yMove)){  // Recursive call
                return true;
            } else{
                sol[next_x][next_y] = -1; // Backtracking
            }
        }
        return false;
    }

     static boolean SolveKnightTour(int N){ 
        int sol[][] = new int [N][N];

        for(int i=0; i<sol.length; i++){  //initilizing the solution matrix
            for(int j=0; j<sol.length; j++){
                sol[i][j] = -1;
            }
        } 
        int xMove[] = {2, 1, -1, -2, -2, -1, 1, 2};
        int yMove[] = {1, 2, 2, 1, -1, -2, -2, -1};

        sol[0][0] = 0; // Starting / Initial => position of knight

        if(useRecursion(0, 0, 1, sol, xMove, yMove)) {
            System.out.println("Solution is not possible ");
            return false;
        } else{
            printSolution(sol);
            return true;
        }
    }
    /*if i and j index is valid or not valid its check */
     static boolean isSafe(int x, int y, int sol[][]){
        return (x>=0 && x<sol.length && y>=0 && y<sol.length && sol[x][y] == -1);
    }
     static void printSolution(int sol[][]) {  // function for printing possible solution
        for(int i=0; i<sol.length; i++){
            for(int j=0; j<sol.length; j++){
                System.out.print(sol[i][j] + " ");
            }
            System.out.println();
        }
    }
     public static void main (String args[]){
        SolveKnightTour(N);
    }
}