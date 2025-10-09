package com.fdmgroup.exercise5_part3;

public class Exercise3point4 {

	public int maxNumber(int[] array) {
		int highest = array[0];
		for (int num: array){
			if (num > highest){
				highest = num;
			}
		}
		return highest;
	}

}
  