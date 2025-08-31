package com.codeganan.controlstatements;

import java.util.Scanner;

public class whishes {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);// TODO Auto-generated method stub
        System.out.println("enter the city name");
        String city=scanner.next();
        if(city.equalsIgnoreCase("hyderabad")) {
        	System.out.println("hello hyderabadi..adaab");
        	
        }else {
        	if(city.equalsIgnoreCase("banglore")) {
            	System.out.println("hello kannadi...namasakara");
            
        }else {
        	System.out.println("please enter valid city");
        }
        	

	}
     scanner.close();
}
}
