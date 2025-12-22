package org.stepdef;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "@src\\test\\resources\\rerun\\project.txt",
						glue = "org\\stepdef",
						plugin = {"json:src\\test\\resources\\report\\json\\product.json",
								"rerun:src\\test\\resources\\rerun\\project.txt"}
							)
public class ReRunnerClass {
	
	
	
	
	

}
