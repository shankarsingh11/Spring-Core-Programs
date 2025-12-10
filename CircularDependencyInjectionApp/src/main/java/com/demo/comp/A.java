package com.demo.comp;

public class A {

    private B b;

    static {

        System.out.println("A.class file is loaded...");
    }

    public A(){
        System.out.println("A :: Zero param constructor");
    }

    public A(B b)
    {
        System.out.println("A :: One Param constructor...");
    }


    public void setB(B b) {
        this.b = b;
        System.out.println("A,setB() method");
    }

    @Override
    public String toString() {
        return "A{" +
                "b=" + b +
                '}';
    }
}
