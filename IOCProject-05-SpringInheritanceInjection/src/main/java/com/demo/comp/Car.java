package com.demo.comp;

public class Car {

    private String regNo;
    private String engineNo;
    private String model;
    private String company;
    private String type;
    private Integer engineCC;
    private String color;
    private String owner;
    private String fuelType;

    static {
        System.out.println("Car.class file is loaded...");
    }

    public Car()
    {
        System.out.println("Car :: Zero param constructor...");
    }

    public Car(String regNo, String engineNo, String model, String company, String type, Integer engineCC, String color, String owner, String fuelType) {
        this.regNo = regNo;
        this.engineNo = engineNo;
        this.model = model;
        this.company = company;
        this.type = type;
        this.engineCC = engineCC;
        this.color = color;
        this.owner = owner;
        this.fuelType = fuelType;

        System.out.println("Car :: 9 Parameter.....");
    }



    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }

    public void setEngineNo(String engineNo) {
        this.engineNo = engineNo;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setEngineCC(Integer engineCC) {
        this.engineCC = engineCC;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    @Override
    public String toString() {
        return "Car{" +
                "regNo='" + regNo + '\'' +
                ", engineNo='" + engineNo + '\'' +
                ", model='" + model + '\'' +
                ", company='" + company + '\'' +
                ", type='" + type + '\'' +
                ", engineCC=" + engineCC +
                ", color='" + color + '\'' +
                ", owner='" + owner + '\'' +
                ", fuelType='" + fuelType + '\'' +
                '}';
    }
}
