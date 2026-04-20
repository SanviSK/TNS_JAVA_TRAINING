package org.tnsif.cap.c2tc.generics;

import java.util.List;

public class ArrayList {   // matches file name

	public static void main(String[] args) {
		
		List<String> list = new java.util.ArrayList<>();

		list.add("abc");

		for (String str : list) {
			System.out.println(str);
		}
	}
}