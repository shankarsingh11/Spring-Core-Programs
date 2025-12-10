package com.demo;

import com.demo.comp.WishMessageGenerator;

import java.time.LocalTime;

public class UsingCoreJavaApp
{
    public static void main( String[] args )
    {

        WishMessageGenerator wmg = new WishMessageGenerator(LocalTime.now());

        System.out.println("Creating a object of target class using one parameterized constructor.."+ wmg);

       String result = wmg.generateMessage("shankar");
        System.out.println(result);


    }
}
