package com.fdmgroup.exercise5_part3;

public class Exercise3point1 {

	public boolean leapYear(int year) {
		if(year % 4 != 0){
			return false;
		}
		if ( year % 400 == 0){
			return true;
		}
		if(year % 100 == 0){
			return false;
		}
		return true;
	}

}
