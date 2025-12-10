package com.demo.comp;

import java.time.LocalTime;

public class WishMessageGenerator {

      private LocalTime time;

      static {
          System.out.println("WishMessageGenerator.class is loaded...");

      }

      public WishMessageGenerator()
      {
          System.out.println("WishMessageGenerator :: Zero param constructor");
      }

      public WishMessageGenerator(LocalTime time){
          this.time = time;
          System.out.println("WishMessageGenerator :: One Param Constructor ");
      }

    public void setTime(LocalTime time) {
        this.time = time;
        System.out.println("Setter method to perform Setter Injection");
        System.out.println(this);
    }

    public String generateMessage(String username)
      {
          int hours = time.getHour();

          if (hours<12)
          {
              return "Good Morning :: " + username;
          } else if (hours<16) {
              return "Good Aftrnoon :: " + username;
          } else if (hours<20) {
              return "Good Evening :: "+ username;
          }else {
              return "Good Night :: " + username;
          }


      }

}
