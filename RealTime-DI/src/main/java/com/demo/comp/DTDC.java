package com.demo.comp;

public class DTDC implements Courier{


    static {
        System.out.println("DTDC.class file is loaded...");
    }

    public DTDC()
    {
        System.out.println("DTDC zero param constructor");

    }

    @Override
    public String delivery(int oid) {

        System.out.println("DTDC.delivered()");
        return "DTDC courier will be delivered with the order id : " + oid + "for the ordered products";
    }

}
