package com.javasection2.com.oops;

public class MethodOverloading {
    public  void add(int a,int b){
        int c=a+b;
        System.out.println(c);
    }
    public  void add(int a,int b,int c){
        int d=a+b+c;
        System.out.println(d);
    }
    public  void add(double a,int b){
        double c=a+b;
        System.out.println(c);
    }
    public  void add(double a,double b){
        double c=a+b;
        System.out.println(c);
    }
    public static void main(String[] args) {
        System.out.println("program starts");
        MethodOverloading mo1=new MethodOverloading();
        mo1.add(23,56);
        mo1.add(20.6,70.6);
        mo1.add(45,78,89);
        mo1.add(45.9,3);


        System.out.println("program ends");
    }
}
