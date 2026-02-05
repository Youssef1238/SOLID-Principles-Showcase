package com.example.DIP;

public class ElectricPowerSwitcher {
    private ISwitchable client;

    public ElectricPowerSwitcher(ISwitchable client){
        this.client = client;
    }

    public void press() {
        this.client.turnOn();
    }
}
