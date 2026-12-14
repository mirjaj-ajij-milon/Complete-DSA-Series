public class OverRiding{
    public static void main (String agrs[]){ 
        Dear d  = new Dear();
        d.eat();
    }
}

class Animal1 { 
    void eat () {
        System.out.println(".(Animal Are Eat Food And Anythings)");
    }

}

class Dear extends Animal1 {
    void eat() {
        System.out.println(".( Dear Are Eat grass )");
    }
}