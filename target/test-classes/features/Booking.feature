Feature: Bookingflight
Scenario Outline: Bookingflight Successfully

Given the user is on welcomepage
And the user selects the departurecity and destinationcity and clicks findflights button
And the user chooses the flight 
When the user enter details name as "<name>",address as "<address>",city as "<city>",state as "<state>",zipcode as "<Zipcode>",creditcardno as "<creditcardNo>",month as "<month>",year as "<year>" and Nameoncard as "<Nameoncard>" from Excel and clicks purchaseFlight icon
Then the user clicks the Traveltheworld icon and validates the welcome page
