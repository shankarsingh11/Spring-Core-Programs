package com.demo.comp;

// target object
public class Flipcart {

    //dependent object
  private Courier courier;
  private Float discount;
    static {
        System.out.printf("Flipkart.java file is loaded..");
    }

    public Flipcart()
    {
        System.out.printf("Flipkart : Zero param constructor....");
    }

    public void setCourier(Courier courier) {
        this.courier = courier;
    }

    public void setDiscount(Float discount) {
        this.discount = discount;
    }
}
