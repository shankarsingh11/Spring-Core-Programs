package com.demo.comp;

import java.time.LocalDate;
import java.util.Set;

public class ContactInfo {

    private Set<Long> phoneNumber;
    private Set<LocalDate> localDates;

    public void setPhoneNumber(Set<Long> phoneNumber) {
        this.phoneNumber = phoneNumber;
        System.out.println("Implementations class is :: " + phoneNumber.getClass().getName());
    }

    public void setLocalDates(Set<LocalDate> localDates) {
        this.localDates = localDates;
    }

    @Override
    public String toString() {
        return "ContactInfo{" +
                "phoneNumber=" + phoneNumber +
                ", localDates=" + localDates +
                '}';
    }
}
