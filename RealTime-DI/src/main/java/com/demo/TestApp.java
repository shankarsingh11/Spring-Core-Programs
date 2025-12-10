package com.demo;

import com.demo.comp.FlipKart;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.IOException;

public class TestApp
{
    public static void main( String[] args ) throws IOException {

        System.out.println("*************application container starting************");
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        System.out.println("**********Application container started..****************");

        System.out.println("Bean of no :: " + context.getBeanDefinitionCount());

        System.out.print("Bean names :: ");
        for (String name : context.getBeanDefinitionNames()) {
            System.out.print(" , " + name);
        }
        System.out.println("\n");
        FlipKart flipKart = context.getBean("fpkt",FlipKart.class);
        System.out.println(flipKart);

       String result =  flipKart.doShopping(new String[] {"Fossil","Tissot"},new  float[] {2342.4f,3424.5f});

        System.out.println(result);


        System.out.println("***********Application Container closed..************");



    }
}
