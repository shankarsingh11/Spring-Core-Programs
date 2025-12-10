package com.demo.comp;

public class BlueDart implements Courier{

    static {
        System.out.printf("BlueDart.java file is loaded..");
    }

    public BlueDart()
    {
        System.out.println("BlueDart:Zero param constructor used");
    }

    @Override
    public String delivery(int oid) {
        return "BlueDart courier will delivered with order id :" + oid;
    }

}
