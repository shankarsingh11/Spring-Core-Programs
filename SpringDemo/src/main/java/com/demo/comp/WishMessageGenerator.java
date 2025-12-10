package com.demo.comp;

import java.time.LocalTime;

// Target Class
public class WishMessageGenerator {

    // Dependent Class
    private LocalTime time;

    static {
        System.out.println("WishMessageGenerator.class is loaded...");
    }

    public WishMessageGenerator(){

        System.out.println("WishMessageGenerator object is instantiated");

    }

    public void setTime(LocalTime time) {
        this.time = time;
        System.out.println("Setter method is called to perform Setter Injection...");
    }

    public String generateMessage(String username){

        int hours = time.getHour(); // get hours using 24 hours format

        if (hours<12){
          return "Good Morning :: " + username;
        } else if (hours<16) {
            return "Good Afternoon :: " + username;
        }else if (hours<20){
            return "Good Evening :: " + username;
        }else {
            return null;
        }


    }


}
