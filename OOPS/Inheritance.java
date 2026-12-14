public class Inheritance{
    public static void main(String args[]){
       human man = new human();
       man.running();
    }
}

class Animal {  // Baase class 
    void eat(){
        System.out.println("Eating .....");
    }

    void breathe(){
        System.out.println("Brerathing .....");
    }
    String color;
}

class fish extends Animal {
    void swim (){
        System.out.println("Swiming....");
    }
}

class bird extends Animal {
    String Flying;
}

class Mammal extends Animal { // Derived class
    int legs;
}

class Shark extends fish { // Hybrid Inheritance 
    String longteth;
}
class bata extends fish { // Hybrid Inheritance 
    String testy;
}
 class Peacook extends bird { // Hybrid Inheritance 
    String dancing;
 }
 class dog extends Mammal { // Hybrid Inheritance 
    String Breed;
 }
 class cat extends Mammal { // Hybrid Inheritance 
    String milk;
 }
 class human extends Mammal { // Hybrid Inheritance 
    String walking;
    void running() {
        System.out.println("Human Are Running Fast .....");
    }
 }


// class dog extends Mammal { // Derived to derived class
//     String Breed;
// }



