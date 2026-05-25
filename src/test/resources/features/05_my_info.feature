Feature: My Info Module

  As an employee,
  I want to view and update my personal and contact details
  So that my profile information is correct and current

  Background:
    Given User is logged in as "Admin" with password "admin123"
    And User navigates to the My Info module

  Scenario: Scenario 21 - Verify My Info page access
    Then User should see the Personal Details sub-tab

  Scenario: Scenario 22 - Update personal details
    When User updates personal details nickname "Shilpa" and other ID "SHID"
    Then Saved nickname should be "Shilpa" and other ID should be "SHID"

  Scenario: Scenario 23 - Update contact details
    When User updates contact details street "200 Nagar St", city "Kadapa", state "AndhraPradesh", zip "516003", and mobile "6578766548"
    Then Saved street should be "200 Nagar St" and mobile should be "6578766548"

  Scenario: Scenario 24 - Save and verify updated information
    Then Saved nickname should be "Shilpa" and other ID should be "SHID"
    And Saved street should be "200 Nagar St" and mobile should be "6578766548"
