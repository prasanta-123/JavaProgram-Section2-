package com.javasection2.com.oops;
 class Bank{
     private  int Accno;
     private String name;
     public void getAccno(){
         System.out.println(Accno);
     }
     public void setAccno(int Accno){
         this.Accno=Accno;
     }
     public void getName(){
         System.out.println(name);
     }
     public void setName(String name){
         this.name=name;
     }
 }
public class Encapsulation {

    public static void main(String[] args) {
        System.out.println("program starts.");
        Bank b1=new Bank();
        b1.setAccno(  78693634);
        System.out.print("Account number:");
        b1.getAccno();
        b1.setName("prasanta");
        System.out.print("user name:");
        b1.getName();
        System.out.println("program ends");
    }
}
