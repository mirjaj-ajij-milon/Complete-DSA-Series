public class RatInAmaze { 

    public static boolean solveRatMaze(int maze[][]){
      int N = maze.length;
      int sol[][] = new int[N][N];
      if(ratMazeutil(maze, 0, 0, sol) == false){
        System.out.println("Solution is not possible ");
        return false;
      }
      printsoln(sol);
      return true;
    }
  
    public static boolean isSafe(int maze[][], int i, int j){ 
      // if(i & j is out of the bound the return false)
      return (i>=0 && i<maze.length && j>=0 && j<maze.length && maze[i][j] == 1);
    }
    public static void printsoln(int sol[][]){
    for(int i=0; i<sol.length; i++){
      for(int j=0; j<sol.length; j++){ 
        System.out.print(sol[i][j]+" ");
      }
      System.out.println();
    }
  } 
  
    public static boolean  ratMazeutil(int maze[][], int i, int j, int sol[][]){ 
      if(i == maze.length-1 && j == maze.length-1 && maze[i][j] == 1) {
        sol[i][j] = 1;
        return true;
      }
      if(isSafe(maze, i, j) == true){
        if(sol[i][j] == 1){
          return false;
        }
        sol[i][j] = 1;
  
        if(ratMazeutil(maze, i+1, j, sol)){
          return true;
        }
        if(ratMazeutil(maze, i, j+1, sol)){
          return true;
        }
        sol[i][j] = 0;
        
        return false ;
      }
      return false;
      
    }
  
    public static void main(String args[]){ 
      int maze[][] = {{1,0,0,0},
      {1,1,0,1},
      {0,1,0,0},
      {1,1,1,1}
    };
    solveRatMaze(maze);
    }
  }
  
  