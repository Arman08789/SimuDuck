package Simuduck;
class Redheadduck extends Duck implements Flyable,Quackable{
    public void display(){
        System.out.println("This is Redheadduck ");
    }
    public void fly()
    {
        System.out.println("Redheadduck is flying ");
    }
    public   void quack(){
        System.out.println("Quack - Quack ");
    }
}