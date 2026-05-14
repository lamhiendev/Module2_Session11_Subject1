package model;

public class Dog extends Animal{
    public Dog(String name){
        this.name = name;
    }
    public void getName(){
        System.out.println("Dog's name is: " + this.name);
    }
}
