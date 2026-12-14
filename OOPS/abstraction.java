
public class abstraction {

    static abstract class Animal {

        Animal() {
            System.out.println("Animal constructor");
        }

        void eat() {
            System.out.println("Animal can eat.");
        }

        abstract void walk();
    }

    static class Horse extends Animal {

        Horse() {
            System.out.println("horse constructor");
        }

        void walk() {
            System.out.println("Horse walks on 4 legs.");
        }
    }

    static class Chicken extends Animal {

        Chicken() {
            System.out.println("Checken constructor ");
        }

        void walk() {
            System.out.println("Chicken walks on 2 legs.");
        }
    }

    public static  void main(String args[]) {

        Chicken c = new Chicken();

    }
}
