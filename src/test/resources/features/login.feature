Feature: Login en Sauce Demo
  
  Scenario: Usuario inicia sesión con credenciales válidas
    Given el usuario abre la página de login
    When ingresa usuario "standard_user" y contraseña "secret_sauce"
    Then debería ver el inventario de productos

  Scenario Outline: Usuario intenta iniciar sesión con credenciales inválidas
    Given el usuario abre la página de login
    When ingresa usuario "<usuario_incorrecto>" y contraseña "<contraseña_incorrecta>"
    Then debería ver un mensaje de error de login

    Examples:
      | usuario_incorrecto | contraseña_incorrecta |
      | locked_out_user    | secret_sauce          |
      | standard_user      | 12345                 |
      | user12345          | secret_sauce          |