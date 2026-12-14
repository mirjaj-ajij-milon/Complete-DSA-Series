public class constructor {
    public static void main(String args[]){
        Student s1 = new Student();
        
        //    Student s1 = new Student("mirjaj");
        //    System.out.println(s1.name);
    }
    
}

class Student{
    String name;
    int roll;

    Student(){
        System.out.println("Contructor is Called........");
    }
}
