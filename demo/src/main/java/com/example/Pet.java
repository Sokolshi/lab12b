package com.example;

public abstract class Pet {
    private String name;
    public Pet(String name){
        this.name=name;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public abstract String speak();
    @Override
    public String toString() {
        return "Pet [name=" + name + "]";
    }
}


