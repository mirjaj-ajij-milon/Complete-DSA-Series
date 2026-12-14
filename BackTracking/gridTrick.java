public class gridTrick{ 
    public static int fact1(int n){
        if(n == 0 ){
            return 1;
        }
        int factNm1 = fact1(n-1);
        int factN = n * factNm1;
        return factN;
    }
    
    public static int fact2(int m){
        if(m ==0 || m ==1){
            return 1;
        } 
        int fctMm1 = fact2(m-1);
        int factM = m * fact2(m-1);
        return factM-1;
    } 
    
    public static int findGridWay(int i, int j, int n, int m) {
        if(i == n-1 && j == m-1){
            return 1;
        } else if(i == n || j == n){
            return 0;
        }
        // int w1 = findGridWay(i+1, j, n, m);
        // int w2 = findGridWay(i, j+1, n, m);

        int fastValue = fact1(n);
        int secvalue = fact2(m);

        return (fastValue + secvalue) / (fastValue * secvalue);
    }
    public static void main(String args[]){ 
        int n = 5;
        int m = 3;
       int res= findGridWay(0, 0, n, m);
       System.out.println(res);
       System.out.println(fact1(n));
    }
}