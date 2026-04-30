Feature: Bannerbuzz InspirationalNeonSign Product select, Add to cart and Order place functionality

   As an Bannerbuzz user,
   I want to navigate to homepage, select product, add this product to the cart and place order
   So that I can purchase this product successfully 
   
   @ProductPurchase @InspirationalSignPurchase
   Scenario: Select InspirationalNeonSign, Add to cart and place order
     Given I am on the Bannerbuzz home page
     When I select InspirationalNeonSign product type from the home page
     Then I redirected to ProductDetails Page
     And I select "Nothing Is Impossible Neon Sign" from available styles
     And I select various configurations for this sign
     And I add to cart this item, increase the quantity to "5" and click on Go To Cart
     And I proceed to checkout and place the order
      
     
     
   
   


