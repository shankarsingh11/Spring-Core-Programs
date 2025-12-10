package com.demo.comp;

import java.util.Arrays;
import java.util.Random;

//Target Class
public class FlipKart {

    // Dependent Object
    private  Courier courier;
    private  Float discount;

    static {

        System.out.println("FlipKart.class file is loaded...");

    }

    public FlipKart()
    {
        System.out.println("FlipKart zero param constructor...");
    }

    public  void setDiscount(Float discount)
    {
        this.discount = discount;
        System.out.println("FlipKart.setDiscount()");
    }

    public void setCourier(Courier courier) {
        this.courier = courier;
        System.out.println("FlipKart.setCourier()");
    }

    // Business Logic
    public  String doShopping(String[] items,float[] price)
    {
        System.out.println("FlipKart.doShopping()");
        System.out.println("Implementation class is :: " + courier.getClass().getName());
        System.out.println("Discount amount is : " + discount);

        int oid = 0;
        Random random = null;
        float billAmt = 0.0f;

        for (Float p : price){
            billAmt += p;

        }
        billAmt = billAmt - (discount*100) % 100.0f;
        random = new Random();

        oid = random.nextInt(1000);
        String msg = courier.delivery(oid);

        return Arrays.toString(items) + " are purchased having prices   " + Arrays.toString(price)  + " with billAmount  " + billAmt + "------>" + msg;
    }
    @Override
    public String toString() {
        return "FlipKart{" +
                "courier=" + courier +
                '}';
    }
}
