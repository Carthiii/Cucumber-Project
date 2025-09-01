Feature: Flipcart Product Search check the user can able to filter the product

Scenario: Search the product and apply filters
Given user is on flipcart home page
When user search for a product "Television"
And user apply for a brand filter "Samsung"
And user apply for a price filter "Price -- Low to High"
Then take a screenshot on the filtered product results
