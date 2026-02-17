package com.loops.starpatterns;

public class Arrows {

	public static void main(String[] args) {
		int n=5,star=0,space=3;
		for(int row=1;row<=n;row++) {
			if(row<=3) {
				star++;
				space--;
			}else {
				star--;
				space++;
			}
			for(int i=1;i<=star;i++)
			System.out.print("*");
			
			System.out.println();
			
		}
		System.out.println("==========================");
		int s=5,stars=0,spaces=3;
		for(int row=1;row<=s;row++) {
			if(row<=3) {
				spaces--;
				stars++;
			}else {
				spaces++;
				stars--;
			}
			for(int i=1;i<=spaces;i++)
				System.out.print(" ");
			for(int i=1;i<=stars;i++)
			System.out.print("*");
			
			System.out.println();
			
		}
		System.out.println("==========================");
		
	}

}
