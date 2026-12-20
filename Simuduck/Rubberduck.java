package Simuduck;

public class Rubberduck extends Duck implements Quackable{

    void display(){
        System.out.println("This is a Rubberduck");
    }
    public   void quack(){
        System.out.println("Squack - Squack ");
    }
}
