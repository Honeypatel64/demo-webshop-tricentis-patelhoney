@computer
Feature: Computer

  @sanity
  Scenario: Verify user should navigate to Computer page successfully
    Given I am on homepage
    When I click on the Computers tab
    Then I should see text "Computers" on Computer page

  @smoke
  Scenario: Verify user should navigate to Desktops page successfully
    Given I am on homepage
    When I click on the Computers tab
    And I click on the Desktops link
    Then I should see text "Desktops" on Desktops page

    @regression
    Scenario Outline: Verify that user should build their own computer and add to cart successfully
      Given I am on homepage
      When I click on the Computers tab
      And I click on the Desktops link
      And I click on the product name "Build your own computer"
      And I select processor "<processor>"
      And I select RAM "<ram>"
      And I select HDD "<hdd>"
      And I select OS "<os>"
      And I select Software "<software>"
      And I click on Add to Cart button
      Then I should see the message "The product has been added to your shopping cart"

      Examples:
        | processor                 | ram       | hdd      | os            | software                    |
        | 2.2 GHz Intel Pentium     | 8GB       | 320 GB   | Vista Home    | Microsoft Office            |
        | 2.5 GHz Intel Pentium     | 4GB       | 400 GB   | Vista Premium | Acrobat Reader              |
        | 2.2 GHz Intel Pentium     | 8GB       | 320 GB   | Vista Home    | Total Commander             |

