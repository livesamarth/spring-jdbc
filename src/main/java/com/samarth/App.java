package com.samarth;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
    	Scanner sc = new Scanner(System.in);
       ApplicationContext ac = new ClassPathXmlApplicationContext("/bean.xml");
       StudentDAO sd = ac.getBean(StudentDAO.class);
       System.out.println("Enter 1 for All Details and 2 for specific student details:");
       int n = sc.nextInt();
       if(n == 1)
    	   sd.getAllDetails();
       else if(n == 2)
       {
    	   System.out.println("Enter Student ID for details:");
    	   int id = sc.nextInt();
    	   sd.getDetails(id);
       }
    	   
    }
}
