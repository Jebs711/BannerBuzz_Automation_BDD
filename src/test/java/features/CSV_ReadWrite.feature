Feature: Read product URL from CSV and write back product price in same file

   @CSVReadWrite @FileReadWrite
   Scenario Outline: Extract price of <Product_Name> and write back to CSV
     Given I navigate to "<Product_URL>"
     Then I extract price of "<Product_Name>" and write back to the "CSV" file

   Examples:

   |Product_Name            |Product_URL                                          |
   |Step and Repeat Banners |https://www.bannerbuzz.com/step-and-repeat-banners/p |
   |Feather Flags           |https://www.bannerbuzz.com/feather-flags/p           |
   |Trade Show Canopy Kit   |https://www.bannerbuzz.com/trade-show-canopy-kit/p   |
