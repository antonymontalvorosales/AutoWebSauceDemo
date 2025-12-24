Feature: Confirmación de compra exitosa

  # Para proceder con la compra, el usuario debe estar logueado y tener productos en el carrito.
  Background:
    Given el usuario abre la página de login
    When ingresa usuario "standard_user" y contraseña "secret_sauce"
    Then debería ver el inventario de productos
    And agrega los siguientes productos al carrito:
      | producto            |
      | Sauce Labs Backpack |
      | Sauce Labs Bike Light |

  Scenario: Usuario completa la compra exitosamente
    And el usuario ingresa al carrito de compras
    Then debería ver los productos listados en el carrito:
      | producto            |
      | Sauce Labs Backpack |
      | Sauce Labs Bike Light |
    And procede al checkout desde el carrito
    When ingresa sus datos en el checkout:
      | campo       | valor     |
      | First Name  | Antony    |
      | Last Name   | QA Tester |
      | Postal Code | 12345     |
    And confirma la orden con el botón Finish
    Then debería ver el mensaje de confirmación "Thank you for your order!"