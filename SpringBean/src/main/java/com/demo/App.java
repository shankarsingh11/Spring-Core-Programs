package com.demo;

import com.demo.comp.WishMessageGenerator;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import java.io.IOException;
import java.util.Arrays;

public class App
{
    public static void main( String[] args ) throws IOException {

        System.out.println("\n***********ApplicationContext Container starting...");
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        System.out.println("No of Beans :: " + context.getBeanDefinitionCount());
        System.out.println("Beans id is :: " + Arrays.toString(context.getBeanDefinitionNames()));
        System.out.println("\n***************************Application Container started...");

        System.in.read();

        WishMessageGenerator wmg =   (WishMessageGenerator) context.getBean("wmg",WishMessageGenerator.class);
        System.out.println("HashCode value of wmg :: " + wmg.hashCode());
        System.out.println(wmg);

        String result = wmg.generateMessage("shankar");
        System.out.println(result + "\n");

        WishMessageGenerator wmg1 = (WishMessageGenerator) context.getBean("wmg",WishMessageGenerator.class);
        System.out.println("HashCode value of wmg :: " + wmg1.hashCode());
        System.out.println(wmg1);

        String result1 = wmg.generateMessage("Dheeraj");
        System.out.println(result1 + "\n");


    }
}
