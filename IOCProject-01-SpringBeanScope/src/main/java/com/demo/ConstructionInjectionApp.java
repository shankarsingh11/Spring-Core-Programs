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
        System.in.read();


        WishMessageGenerator wishMessage1 = context.getBean("wmg1",WishMessageGenerator.class);
        System.out.println(wishMessage1 + " Available at :: " + wishMessage1.hashCode());


        WishMessageGenerator wishMessage2 = context.getBean("wmg2",WishMessageGenerator.class);
        System.out.println(wishMessage2 + "  Available at : " + wishMessage2.hashCode());


        System.out.println("***********Application Container closed..************");



    }
}
