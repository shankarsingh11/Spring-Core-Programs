package com.demo.comp;

public class FirstFlight implements Courier{


    static {
        System.out.println("FirstFlight.class file is loaded...");
    }

    public FirstFlight()
    {
        System.out.println("FirstFlight zero param constructor");

    }


    @Override
    public String delivery(int oid) {


        System.out.println("FirstFlight.delivered()");
        return "FirstFlight courier will be delivered with the order id : " + oid + "for the ordered products";

    }

}
