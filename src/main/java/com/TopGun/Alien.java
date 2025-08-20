package com.TopGun;

public class Alien {
    
    private int age;
//    private Laptop laptop;
    private Computer com;
    Alien(){
        System.out.println("Object Created");
    }
    
//    Alien(int age, Laptop laptop){
//        this.age = age;
//        this.laptop = laptop;
//    }
    
    public int getAge(){
        return age;
    }
    
    public void setAge(int age){
        this.age = age;
    }
    
    void home(){
        System.out.println("Aliens are from Miller Planet!");
    }
    
    public Computer getCom(){
        return com;
    }
    
    public void setCom(Computer com){
        this.com = com;
    }

//    public Laptop getLaptop() {
//        return laptop;
//    }
//
//    public void setLaptop(Laptop laptop) {
//        this.laptop = laptop;
//    }

    void code(){
        System.out.println("Alien is coding");
        com.compile();
    }
}
