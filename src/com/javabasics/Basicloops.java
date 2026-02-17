package com.javabasics;

public class Basicloops {

	public static void main(String[] args) {
		int a=1; //start
		while(a<4) {  //condition
			System.out.println(a);
			a++; //updation
		}
		int b=4;
		do {
			System.out.println("b:"+b);
			b++;
		}while(b<4);
		
		for(int i=1; i<4;i++) {
			System.out.println("i:"+i);
		
		}
		for(int i=1;i<=3;i++) {
			System.out.println("***");
		}
		
	  
	}


}