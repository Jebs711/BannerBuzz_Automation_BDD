Feature: Read product URL from Excel and write back product price in same file

   @ExcelReadWrite @FileReadWrite
   Scenario Outline: Extract price of <Product_Name> and write back to Excel
     Given I navigate to "<Product_URL>"
     Then I extract price of "<Product_Name>" and write back to the "Excel" file

   Examples:

   |Product_Name            |Product_URL                                          |
   |Step and Repeat Banners |https://www.bannerbuzz.com/step-and-repeat-banners/p |
   |Feather Flags           |https://www.bannerbuzz.com/feather-flags/p           |
   |Trade Show Canopy Kit   |https://www.bannerbuzz.com/trade-show-canopy-kit/p   |
