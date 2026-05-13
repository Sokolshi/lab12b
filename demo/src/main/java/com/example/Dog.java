package com.example;

public class Dog extends Pet{
    public Dog(String name){
        super(name);
    }
    public String speak(){
        return getName()+"how how!";
    }
}

