package com.example;

public class Bird extends Pet{
    public Bird(String name){
        super(name);
    }
    public String speak(){
        return getName()+"Jiw jiw!";
    }
}