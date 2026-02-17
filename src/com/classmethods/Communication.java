package com.classmethods;

public class Communication {

	public static void main(String[] args) {
		Communication.call("Anushka", "Kohli");
		Communication.call("Rashmika", "Vijay");
	}

	private static void call(String heroine, String hero) {
		System.out.println("heroine" + heroine + "is continuously takling on moblie with" + hero);
	}

}
