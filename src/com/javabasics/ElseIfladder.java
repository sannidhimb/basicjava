package com.javabasics;

public class ElseIfladder {

	public static void main(String[] args) {
		int age=1;
		if(age >=22 && age<=32) {
			System.out.println("Eligible for marraige");
			
		}else if(age<22) {
			System.out.println("Have some patience and come when u reach 22");
		}else {
			System.out.println("u have lot of patience try ur best");
		}
		int num=40;
		if(num>=22 && num<=32) {
			System.out.println("Number in the range");
		}else if(num<22) {
			System.out.println("Number is in below the range");
		}else {
			System.out.println("Out of range");
		}
		
		}

	}


