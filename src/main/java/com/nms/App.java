package com.nms;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        
    	
    	ApplicationContext context = 
    			new ClassPathXmlApplicationContext("beans.xml");
    	
    	MyMessage myMessageBean = (MyMessage) context.getBean("bean1");
    	
    	System.out.println("My message : " + myMessageBean.getMessage());
    	
        MyMessage obj1 = (MyMessage) context.getBean("bean2");
    	
    	System.out.println("My message : " + obj1.getMessage());
    }
}
