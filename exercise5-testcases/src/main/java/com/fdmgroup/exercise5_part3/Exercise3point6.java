package com.fdmgroup.exercise5_part3;

public class Exercise3point6 {

	public String[] reverseStringArray(String[] array) {
		String[] reversedArray = new String[array.length];
		for (int i = array.length-1, index=0; i>=0; i--,index++){
			reversedArray[index] = array[i];
		}
		return reversedArray;
	}

}
