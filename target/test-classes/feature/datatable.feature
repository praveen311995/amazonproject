Feature: user searches product in amazon

Background:
Given when user launches amazon browser


@sanity
Scenario: User search the product with correct credentials

When user searches the product and click the product
		|mobiles|tv|remote|
		|samsung s24|samsung tv|lg remote|
		|vivo |sony tv|sony remote|
		
Then user closes the browser

@smoke
Scenario: User search the product with correct credentials

When user searches the products and click the product
		|tree|gdhgf|gjhgjhgj|
		|samsung s24|samsung tv|lg remote|
		|vivo |sony tv|sony remote|
		
Then user closes the browser

@Regression	
Scenario: User search the product with correct credentials

When user searches the products and clicks the product
		|mobiles|tv|
		|vivo mobiles|lg tv|
		|samsung mobile|redmi tv|
		|apple mobile|apple tv|
		
				
Then user closes the browser