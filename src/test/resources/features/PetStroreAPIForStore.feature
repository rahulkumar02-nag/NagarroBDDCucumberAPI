Feature: Pet Store API Test

Background:
  Given I set Base URI
  And I set header "Content-Type" to "application/json"
  And I set header "Accept" to "application/json"
  And I set header "api_key" to "helloRahul123"

Scenario: Create order in Pet Store using POST API

  And I set request body

  When I send POST request to "/store/order"

  Then I should get status code 200
  And I should validate response header "Content-Type" is "application/json"
  And I should validate response time is within acceptable limit

  And I should validate "id" is not null
  And I should validate "id" is a valid integer
  And I should store order id

  And I should validate "petId" is not null
  And I should validate "petId" is a valid integer

  And I should validate "shipDate" is in format "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"

  And I should validate "status" is one of:
    | placed    |
    | approved  |
    | delivered |


Scenario: Get Inventory details of Pet Store

  Given I set endpoint "/store/inventory"

  When I send GET request

  Then I should get status code 200
  And I should validate response header "Content-Type" is "application/json"
  And I should validate response time is within acceptable limit


Scenario: Get the Purchase order by ID

  Given I set endpoint "/store/order/{id}"
  And I use stored order id

  When I send GET request

  Then I should get status code 200
  And I should validate response header "Content-Type" is "application/json"
  And I should validate response time is within acceptable limit

  And I should validate "id" is not null
  And I should validate "id" is a valid integer
  And I should validate "id" is greater than 0

  And I should validate "shipDate" is in format "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"

  And I should validate "status" is one of:
    | placed    |
    | approved  |
    | delivered |


Scenario: Delete the Purchase order by ID

  Given I set endpoint "/store/order/{id}"
  And I use stored order id

  When I send DELETE request

  Then I should get status code 200
  And I should validate response header "Content-Type" is "application/json"
  And I should validate response time is within acceptable limit

  And I should validate "id" is a valid integer
  And I should validate "id" is greater than 0