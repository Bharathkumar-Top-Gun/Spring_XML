package com.TopGun;

public class Laptop implements Computer {
    
    Laptop(){
        System.out.println("Laptop object is created");
    }
    
    @Override
    public void compile(){
        System.out.println("Code compiled using laptop");
    }
}
