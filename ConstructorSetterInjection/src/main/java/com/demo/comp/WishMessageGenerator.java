package com.demo.comp;

import java.time.LocalDate;

//Target Class (User-defined)
public class WishMessageGenerator {

    // Dependent Class (Pre-defined)
      private LocalDate date;

      static {
          System.out.println("WishMessageGenerator.class is loaded...");

      }
      public WishMessageGenerator()
      {
          System.out.println("WishMessageGenerator object is instantiated :: using zero parameter");
      }

      public WishMessageGenerator(LocalDate date){
          this.date = date;
          System.out.println("WishMessageGenerator object is instantiated :: One Param Constructor ");
          System.out.println(date);
      }

      public void setDate(LocalDate date)
      {
          this.date = date;
          System.out.println("Setter method is called to perform setter injection...");
          System.out.println(date);
      }

    @Override
    public String toString() {
        return "WishMessageGenerator{" +
                "date=" + date +
                '}';
    }

}
