package org.stepdef;

import org.junit.AfterClass;
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src\\test\\resources\\feature\\datatable.feature",
					glue = "org\\stepdef",
					dryRun = false,
					tags = "@Regression",
					plugin = {"html:src\\test\\resources\\report\\html",
							"junit:src\\test\\resources\\report\\junit\\product.xml",
							"json:src\\test\\resources\\report\\json\\product.json",
							"rerun:src\\test\\resources\\rerun\\project.txt"})
public class RunnerClass {
	
	
	@AfterClass
	public static void generateReport() {
		
		Report.jvmreportGeneration("src\\test\\resources\\report\\json\\product.json");

	}
	
	

}
