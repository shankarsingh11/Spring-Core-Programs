package com.demo.comp;

public class B {

    private A a;

    static {

        System.out.println("B.class file is loaded...");
    }

    public B(){
        System.out.println("B :: Zero param constructor");
    }

    public B(A a){
        System.out.println("B :: One param constructor...");
    }

    public void setA(A a) {
        this.a = a;
        System.out.println("B.setA() method");
    }

    @Override
    public String toString() {
        return "B{" +
                "a=" + a +
                '}';
    }
}
