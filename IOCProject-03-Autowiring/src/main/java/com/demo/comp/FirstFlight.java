package com.demo.comp;

public class FirstFlight implements Courier{


    static {
        System.out.printf("FirstFlight.java file is loaded..");
    }

    public FirstFlight()
    {
        System.out.println("FirstFlight: Zero param constructor used..");
    }
    @Override
    public String delivery(int oid) {
        return "FirstFlight courier will delivered with order id :" + oid;
    }
}
