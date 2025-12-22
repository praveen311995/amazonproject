package org.stepdef;


import java.util.Date;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class HooksClass extends BaseClass {
	
	public static void dateAndTime() {
		
		Date d=new Date();
		System.out.println(d);
		
	}
	@Before
	public void beforeTest() {
		dateAndTime();
		

	}
	
	@After
	public void afterTest() {
		dateAndTime();

	}

}
