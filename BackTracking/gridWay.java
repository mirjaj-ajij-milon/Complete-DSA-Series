public class gridWay{ 
    public static int printgridWays(int i,int j, int n, int m){ 
        if(i == n-1 && j ==  m-1){ // Check the n-1,m-1 cell
            return 1;
        } else if(i == n || j == n){ // Check the total number of boundary
            return 0;
        }
        int w1 = printgridWays(i, j+1, n, m);
        int w2 = printgridWays(i+1, j, n, m);
        return w1 + w2;
    }
    public static void main(String args[]){
        int n=3;
        int m=3;
        System.out.println(printgridWays(0, 0, n, m));
    }
}