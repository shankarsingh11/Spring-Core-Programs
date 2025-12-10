package com.demo.comp;

public class BlueDart  implements  Courier{


    static {
        System.out.println("BlueDart.class file is loaded...");
    }

    public BlueDart()
    {
        System.out.println("BlueDart zero param constructor");

    }
    @Override
    public String delivery(int oid) {

        System.out.println("BlueDart.delivered()");
        return "BlueDart courier will be delivered with the order id "  + oid + " for the ordered products";
    }
}
