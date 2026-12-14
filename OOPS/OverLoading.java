public class OverLoading {

    // This is Example of Methode OverLoading 
    public static void main(String[] args) { 
        claculator cal = new claculator ();

       
        System.out.println(cal.sum(10,20));
        System.out.println(cal.sum((float)5.3,(float)0.0));
        System.out.println(cal.sum(10,20,10));
        
    }
}

class claculator {

    int sum(int a, int b){
        return a+b;
    }

    float sum(float a, float b) {
        return a + b;
    }

    int sum(int a, int b, int c) {
        return a+b+c;
    }
}