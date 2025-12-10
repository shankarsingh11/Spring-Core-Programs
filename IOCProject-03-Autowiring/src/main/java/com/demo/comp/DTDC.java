package com.demo.comp;

public class DTDC implements Courier{


    static {
        System.out.printf("DTDC.java file is loaded..");
    }


    public DTDC(){
        System.out.println("DTDC: Zero param constructor");
    }

    @Override
    public String delivery(int oid) {
        return "DTDC courier will delivered with order id :" + oid;
    }
}
