Feature: Login Application

Background:

Given User opens the application

Scenario Outline: All Credentials

Given User entered username "<name>" in the field
And User entered password "<password>" in the field
And User clicked on the login btn

Examples:
|name|password|
|maruthatcf|mptcf@2309|
|mukeshe912|mukeshe912|
|Admin130|admin@123|


