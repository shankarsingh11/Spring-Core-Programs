package com.demo;

import com.demo.comp.WishMessageGenerator;

import java.time.LocalDate;
import java.time.LocalTime;

public class UsingCoreJavaApp
{
    public static void main( String[] args )
    {

        WishMessageGenerator wmg = new WishMessageGenerator(LocalDate.now());

        System.out.println("Creating a object of target class using one parameterized constructor.."+ wmg);





    }
}
