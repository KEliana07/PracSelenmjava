Feature: Registro de nuevos usuarios en Parabank

  Scenario: Registrar usuario con información válida
  Given que ingreso a la página de registro 
    When completo el formulario con datos válidos 
    And hacer click en el botón Register
    Then debería visualizar un mensaje de registro exitoso
