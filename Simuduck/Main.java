package Simuduck;

 public class Main{

    public static void main(String[] args){
        Mallardduck d=new Mallardduck();
        System.out.println("------------Mallardduck----------");
        d.quack();
        d.swim();
        d.display();
        d.fly();
        Redheadduck d2 =new Redheadduck();
        System.out.println("------------Redheadduck-----------");
        d2.quack();
        d2.swim();
        d2.display();
        d2.fly();

        System.out.println("------------Rubberduck------------");
        Rubberduck d3=new Rubberduck();
        d3.quack();
        d3.swim();
        d3.display();
        System.out.println("------------Decoyduck-------------");
        Decoyduck d4=new Decoyduck();
        d4.display();
    }
 }