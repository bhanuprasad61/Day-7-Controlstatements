package com.codeganan.controlstatements;

import java.util.Scanner;

public class atm {

	public static void main(String[] args) {
	    Scanner scanner=new Scanner(System.in);
	    double accountBalance=500000.0;
	    System.out.println("enter withdraw Amount:");
	    double withdraw=scanner.nextDouble();
	    if(withdraw<=accountBalance) {
	    	accountBalance-=withdraw;
	    	System.out.println("withdrawamount"+withdraw+"successfully...availble balance is"+accountBalance);
	    	
	    }else {
	    	System.out.println("insufficient funds");
	    }
	    scanner.close();

	}

}
