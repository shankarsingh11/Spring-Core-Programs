package com.demo;

import com.demo.comp.Printer;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.IOException;

public class TestApp
{
    public static void main( String[] args ) throws IOException {

        System.out.println("*************application container starting************");
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        System.out.println("**********Application container started..****************");
             System.in.read();


        Printer printer1 = context.getBean("printer",Printer.class);
        System.out.println(printer1);

        Printer printer2 = context.getBean("printer",Printer.class);
        System.out.println(printer2);

        System.out.println("***********Application Container closed..************");

        

    }
}
