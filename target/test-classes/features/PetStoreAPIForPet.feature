Feature: PetStore End-to-End API Validation (POST, GET, PUT, DELETE)

  Scenario: Complete Pet Lifecycle Validation

    # ------------------ CREATE PET ------------------
    Given I set Base URI
    And I set header "accept" to "application/json"
    And I set header "Content-Type" to "application/json"
    And I set request body for creating pet

    When I send POST request to "/pet"

    Then I validate status code 200

    # Validate POST response
    And I validate response field "id" is not null
    And I store pet id
    And I validate response field "name" is "doggie"
    And I validate response field "status" is "available"
    And I validate response field "category.id" is 0
    And I validate response field "category.name" is "string"
    And I validate response field "photoUrls[0]" is "string"
    And I validate response field "tags[0].id" is 0
    And I validate response field "tags[0].name" is "string"


    # ------------------ GET PET ------------------
    Given I set endpoint "/pet/{id}"
    And I use stored pet id

    When I send GET request

    Then I validate status code 200

    # Validate GET response
    And I validate stored pet id in response
    And I validate response field "name" is "doggie"
    And I validate response field "status" is "available"
    And I validate response field "category.id" is 0
    And I validate response field "category.name" is "string"
    And I validate response field "photoUrls[0]" is "string"
    And I validate response field "tags[0].id" is 0
    And I validate response field "tags[0].name" is "string"


    # ------------------ UPDATE PET ------------------
    Given I set header "Content-Type" to "application/json"
    And I set request body for updating pet

    When I send PUT request to "/pet"

    Then I validate status code 200

    # Validate PUT response
    And I validate stored pet id in response
    And I validate response field "name" is "tommy"
    And I validate response field "status" is "available"
    And I validate response field "category.id" is 0
    And I validate response field "category.name" is "string"
    And I validate response field "photoUrls[0]" is "string"
    And I validate response field "tags[0].id" is 0
    And I validate response field "tags[0].name" is "string"


    # ------------------ DELETE PET ------------------
    Given I set header "api_key" to "helloRahul123"
    And I set endpoint "/pet/{id}"
    And I use stored pet id

    When I send DELETE request

    Then I validate status code 200
    And I validate deleted pet id