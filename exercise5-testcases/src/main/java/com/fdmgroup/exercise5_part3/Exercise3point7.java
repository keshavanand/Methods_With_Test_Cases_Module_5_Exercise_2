package com.fdmgroup.exercise5_part3;

import java.util.Arrays;

public class Exercise3point7 {

	public boolean isAnagram(String string1, String string2) {
		char[] char1 = string1.toCharArray();
		char[] char2 = string2.toCharArray();

		Arrays.sort(char1);
		Arrays.sort(char2);

		string1 = new String(char1);
		string2 = new String(char2);

		return string1.equals(string2);
	}

}
