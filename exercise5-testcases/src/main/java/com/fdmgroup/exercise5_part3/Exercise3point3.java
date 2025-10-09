package com.fdmgroup.exercise5_part3;

public class Exercise3point3 {

	public int arrayFrequency(int[] array, int number) {
		int occurence = 0;
		for(int num: array){
			if (num == number){
				occurence +=1;
			}
		}
		return occurence;
	}

}
