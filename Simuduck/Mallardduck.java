 package Simuduck;
 class Mallardduck extends Duck implements Flyable , Quackable 
 {
    public void display(){
        System.out.println("this is mallardduck ");
    }
    public void fly()
    {
System.out.println("Mallardduck is flying ");
    }
    public  void quack(){
        System.out.println("Quack - Quack ");
    }
}