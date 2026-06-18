Feature: Individual PetStore API tests

  Background:
    * url baseUrl
    * def petId = 12345
    * def petIdB = 01234

  @AddPet
  Scenario: Add a pet to the shop
    Given path 'pet'
    And request { "id": #(petId), "name": "Doggie", "status": "available" }
    When method post
    Then status 200
    * print response

  @ConsultPet
  Scenario: View the registered pet (Search by ID)
    Given path 'pet', petId
    When method get
    Then status 200
    And match response.name == 'Doggie'
    * print response

  @UpdatePet
  Scenario: Update name and status to "sold"
    Given path 'pet'
    And request { "id": #(petId), "name": "Firulais", "status": "sold" }
    When method put
    Then status 200
    * print response

  @SearchByStatus
  Scenario: View the modified pet by status
    Given path 'pet/findByStatus'
    And param status = 'sold'
    When method get
    Then status 200
    * def petFound = karate.filter(response, function(x){ return x.id == petId })[0]
    And match petFound.name == 'Firulais'
    And match petFound.status == 'sold'

  @GetInvalidPet
  Scenario: Attempting to look up a pet that does not exist
    Given path 'pet', petIdB
    When method get
    Then status 404
    * print response
    And match response.message == 'Pet not found'
