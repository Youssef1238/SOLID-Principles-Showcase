package com.example.DIP;

public class Fan implements ISwitchable{

    public void turnOn(){
        System.out.println("Fan Turned On.");
    }
    public void turnOff(){
        System.out.println("Fan Turned Off.");
    }
}
