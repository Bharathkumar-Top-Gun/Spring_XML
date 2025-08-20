package com.TopGun;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App
{
    public static void main( String[] args ) {
        
        //applicationcontext is the container for bean and we need container to store objs(beans)
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
        //here at line no 10, obj will be created by referring the spring.xml file
//        Alien alien = new Alien();
//        alien.home();

        Alien alien = (Alien) context.getBean("alien");
        //"alien" id name which we need to get from xml config file
        //here created obj will be used by wiring 
        alien.home(); //we are using obj in the container
//        alien.age = 10;
//        System.out.println(alien.getAge());
        
        alien.code();

        Alien alien1 = (Alien) context.getBean("alien");
//        System.out.println(alien1.getAge());
    }
}
