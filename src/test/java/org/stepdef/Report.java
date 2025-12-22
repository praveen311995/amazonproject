package org.stepdef;

import java.io.File;
import java.util.LinkedList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class Report {
	
	
	public static void jvmreportGeneration(String path) {
		
		File f=new File("src\\test\\resources\\report\\Jvm");
		
		Configuration c=new Configuration(f, "amazon");
		c.addClassifications("window", "window-11");
		c.addClassifications("tool", "selenium");
		
		List<String> l=new LinkedList<String>();
		l.add(path);
		
		ReportBuilder r=new ReportBuilder(l, c);
		r.generateReports();

	}
	

}
