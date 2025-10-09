package com.fdmgroup.exercise5_part3;

import java.util.ArrayList;

public class Exercise3point5 {

	public int[] extractEvenArray(int[] array) {
		ArrayList<Integer> evenArrayList = new ArrayList<>();

		for(int num: array){
			if(num%2==0){
				evenArrayList.add(num);
			}
		}

		return evenArrayList.stream().mapToInt(i->i).toArray();
	}

}
