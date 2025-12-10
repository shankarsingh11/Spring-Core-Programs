package com.demo.test;

import com.demo.controller.MainController;
import com.demo.vo.CustomerVO;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.IOException;
import java.util.Scanner;

public class TestApp {
    public static void main(String[] args) throws IOException {

        // Reading the inputs

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the CustomerName :: ");
        String customerName = sc.nextLine();

        System.out.println("Enter the CustomerAddress :: ");
        String customerAddress = sc.nextLine();

        System.out.println("Enter the principalAmount :: ");
        String pamt = sc.nextLine();

        System.out.println("Enter the rateOfInterest :: ");
        String rate = sc.nextLine();

        System.out.println("Enter the timePeriod :: ");
        String time = sc.nextLine();

        CustomerVO customerVO = new CustomerVO();
        customerVO.setCustomerName(customerName);
        customerVO.setCustomerAddress(customerAddress);
        customerVO.setPamt(pamt);
        customerVO.setRate(rate);
        customerVO.setTime(time);


        System.out.println("-------Container Starting--------");
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        System.out.println();
        System.out.println("------------Container started---------");
        System.out.println(context);

        System.out.println();

        MainController controller =  context.getBean("customerController", MainController.class);

        try {
            String result = controller.processCustomer(customerVO);
            System.out.println(result);
        } catch (Exception e) {
            System.out.println("Internal Problem try Again...." + e.getMessage());
            throw new RuntimeException(e);
        }

        System.out.println("-------Container Stopped---");


         sc.close();
    }
}
