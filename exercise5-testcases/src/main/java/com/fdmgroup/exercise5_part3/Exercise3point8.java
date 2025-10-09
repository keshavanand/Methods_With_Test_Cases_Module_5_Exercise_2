package com.fdmgroup.exercise5_part3;
import java.util.Arrays;

public class Exercise3point8 {

	public double medianNumber(double[] numbers) {
		Arrays.sort(numbers);
		double median;
		int arrLength = numbers.length;
		int mid = arrLength/2;

		if(arrLength%2 == 0){
			median = (numbers[mid] + numbers[mid-1]) / 2; 
		}
		else{
			median = numbers[mid];
		}
		return median;
	}

}
