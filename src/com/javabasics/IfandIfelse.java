package com.javabasics;

public class IfandIfelse {
	public static void main(String[] args) {
		
		int money=120;
		if (money>=100) {
			System.out.println("Watch movie have fun");
			
			}
		int drivingAge=1;
		if(drivingAge>=18 && drivingAge<=62) {
			System.out.println("eligible for driving license");
			}else {
			System.out.println("Not eligible for license");
		}
		int number=5;
		if(number>=22 && number<=32) {
			System.out.println("Number is in Range");
		}else {
			System.out.println("Number not in Range");
		}
	}

}
