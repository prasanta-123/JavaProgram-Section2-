package com.javasection2.com.oops;
 class Animal{
     public void sleep(){
         System.out.println("animal is sleeping");
     }

}
class Lion extends Animal{
    @Override
    public void sleep() {
        System.out.println("Lion is sleeping");
    }
}
class Tiger extends Animal{
     @Override
    public void sleep(){
         System.out.println("tiger is sleeping");
     }
}
public class MethodOverriding {
    public static void main(String[] args) {
        System.out.println("program starts");
//        Animal a1=new Animal();
//        a1.sleep();
//        Tiger t1=new Tiger();
//        t1.sleep();
//        Lion l1=new Lion();
//        l1.sleep();

        Animal a1=new Lion();
        Animal a2=new Tiger();
        Animal a3=new Animal();
        a1.sleep();//lion is sleeping
        a2.sleep();//tiger is sleeping
        a3.sleep();// animal is sleeping
        System.out.println("prgram ends");

    }
}
