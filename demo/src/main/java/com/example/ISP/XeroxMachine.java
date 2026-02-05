package com.example.ISP;

public class XeroxMachine implements IPrinter, IFaxer, IScanner /* SmartDevice */ {
    public void print(){
        System.out.println("the XeroxMachine is Printing...");
    }
    public void fax(){
        System.out.println("the XeroxMachine is Faxing...");
    }
    public void scan(){
        System.out.println("the XeroxMachine is Scanning...");
    }
}
