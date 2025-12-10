package com.demo;

import com.demo.comp.WishMessageGenerator;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.IOException;

public class ConstructionInjectionApp
{
    public static void main( String[] args ) throws IOException {

        System.out.println("*************application container starting************");
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        System.out.println("**********Application container started..****************");

        WishMessageGenerator wishMessage = context.getBean("wmg",WishMessageGenerator.class);
        System.out.println(wishMessage);
        System.in.read();

        String message = wishMessage.generateMessage("shankar");
        System.out.println(message);


        System.out.println("***********Application Container closed..************");

    }
}
