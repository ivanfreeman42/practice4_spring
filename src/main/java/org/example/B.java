package org.example;

public class B extends A{
    @Override
    public void process(Object o){
        IO.println("B PROCESSING");
    }
    public void process(String s){
        IO.println("STRING PROCESSING");
    }
}
