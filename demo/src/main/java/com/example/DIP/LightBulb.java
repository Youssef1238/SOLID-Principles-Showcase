package com.example.DIP;

public class LightBulb implements ISwitchable{


    public void turnOn(){
        System.out.println("Light Bulb Turned On.");
    }
    public void turnOff(){
        System.out.println("Light Bulb Turned Off.");
    }
}
