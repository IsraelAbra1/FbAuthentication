package com.example.fbauthentication;

public class MyDetailsInFb {
    private String name;
    private String type;
    private int price;

    public MyDetailsInFb(String name, String type, int price) {
        this.name = name;
        this.type = type;
        this.price = price;

    }

    // MUST have the constructor  for the FireBase
    public MyDetailsInFb() {
    }

    // MUST generate getters and setters for the FireBase


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "MyDetailsInFb{" +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", price=" + price +
                '}';
    }
}
