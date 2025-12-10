package com.demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.IOException;
import java.util.Arrays;

public class ClientApp
{
    public static void main( String[] args ) throws IOException {

        System.out.println("*************application container starting************");
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        System.out.println("**********Application container started..****************");
        System.out.println("Bean Id is :: " + Arrays.toString(context.getBeanDefinitionNames()));
         System.in.read();

        System.out.println("***********Application Container closed..************");

        

    }
}
