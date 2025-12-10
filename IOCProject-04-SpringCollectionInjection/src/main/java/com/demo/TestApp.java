package com.demo;

import com.demo.comp.College;
import com.demo.comp.ContactInfo;
import com.demo.comp.MarksInfo;
import com.demo.comp.UniversityInfo;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.IOException;
import java.util.Arrays;

public class TestApp
{
    public static void main( String[] args ) throws IOException {

        System.out.println("*************application container starting************");
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        System.out.println("**********Application container started..****************");

        System.out.println("Bean Id is :: " + Arrays.toString(context.getBeanDefinitionNames()));

        System.out.println("Bean id is :: " + context.getBeanDefinitionNames());


        MarksInfo marksInfo = context.getBean("marks",MarksInfo.class);
        System.out.println(marksInfo);

        College college = context.getBean("clg",College.class);
        System.out.println(college);

        ContactInfo contactInfo = context.getBean("contact",ContactInfo.class);
        System.out.println(contactInfo);

        UniversityInfo universityInfo = context.getBean("university",UniversityInfo.class);
        System.out.println(universityInfo);



        System.out.println("***********Application Container closed..************");

        

    }
}
