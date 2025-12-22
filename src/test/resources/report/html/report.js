$(document).ready(function() {var formatter = new CucumberHTML.DOMFormatter($('.cucumber-report'));formatter.uri("file:src/test/resources/feature/datatable.feature");
formatter.feature({
  "name": "user searches product in amazon",
  "description": "",
  "keyword": "Feature"
});
formatter.background({
  "name": "",
  "description": "",
  "keyword": "Background"
});
formatter.before({
  "status": "passed"
});
formatter.step({
  "name": "when user launches amazon browser",
  "keyword": "Given "
});
formatter.match({
  "location": "StepDefinition.when_user_launches_amazon_browser()"
});
formatter.result({
  "status": "passed"
});
formatter.scenario({
  "name": "User search the product with correct credentials",
  "description": "",
  "keyword": "Scenario",
  "tags": [
    {
      "name": "@Regression"
    }
  ]
});
formatter.step({
  "name": "user searches the products and clicks the product",
  "rows": [
    {
      "cells": [
        "mobiles",
        "tv"
      ]
    },
    {
      "cells": [
        "vivo mobiles",
        "lg tv"
      ]
    },
    {
      "cells": [
        "samsung mobile",
        "redmi tv"
      ]
    },
    {
      "cells": [
        "apple mobile",
        "apple tv"
      ]
    }
  ],
  "keyword": "When "
});
formatter.match({
  "location": "StepDefinition.user_searches_the_products_and_clicks_the_product(DataTable)"
});
formatter.result({
  "error_message": "java.lang.IndexOutOfBoundsException: Index 4 out of bounds for length 3\r\n\tat java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)\r\n\tat java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)\r\n\tat java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)\r\n\tat java.base/java.util.Objects.checkIndex(Objects.java:385)\r\n\tat java.base/java.util.ArrayList.get(ArrayList.java:427)\r\n\tat java.base/java.util.Collections$UnmodifiableList.get(Collections.java:1501)\r\n\tat org.stepdef.StepDefinition.user_searches_the_products_and_clicks_the_product(StepDefinition.java:100)\r\n\tat ✽.user searches the products and clicks the product(file:src/test/resources/feature/datatable.feature:30)\r\n",
  "status": "failed"
});
formatter.step({
  "name": "user closes the browser",
  "keyword": "Then "
});
formatter.match({
  "location": "StepDefinition.user_closes_the_browser()"
});
formatter.result({
  "status": "skipped"
});
formatter.after({
  "status": "passed"
});
});