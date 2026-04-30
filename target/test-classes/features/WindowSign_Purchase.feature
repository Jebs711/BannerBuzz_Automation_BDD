Feature: Bannerbuzz WindowSign Product select, Add to cart and Order place functionality

   As an Bannerbuzz user,
   I want to navigate to homepage, select product, add this product to the cart and place order
   So that I can purchase this product successfully 
   
   @ProductPurchase @WindowSignPurchase
   Scenario: Select WindowSign, Add to cart and place order
     Given I am on the Bannerbuzz home page
     When I select WindowSign product type from the home page
     Then I redirected to Product Listing Page
     And I select "Die-Cut Opaque Window Decals" from Listing Page
     Then I redirected to ProductDetails Page
     And I select various configurations for this Window sign
     And I click on Design Method and Upload Artwork
     And I add to cart this item, increase the quantity to "5" and click on Go To Cart
     And I proceed to checkout and place the order
      
     
     
   
   


