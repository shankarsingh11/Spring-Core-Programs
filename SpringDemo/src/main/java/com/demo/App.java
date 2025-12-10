package com.demo;

import com.demo.comp.WishMessageGenerator;

import java.time.LocalTime;

public class App
{
    public static void main( String[] args )
    {

      WishMessageGenerator wmg =  new WishMessageGenerator();

      wmg.setTime(LocalTime.now());

      String result = wmg.generateMessage("shankar");
        System.out.println(result);

    }
}
