package com.spring;

public class Student {

    private int id;
    private String name;
    private Address address;

    public void setId(int id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAddress(Address address) {
        this.address = address;
    }
    public void displayStudent() {
        System.out.println("Student Details");
        System.out.println("----------------");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);

        System.out.println("\nAddress Details");
        System.out.println("----------------");
        if (address != null) {
            address.displayAddress();
        }
    }
}
