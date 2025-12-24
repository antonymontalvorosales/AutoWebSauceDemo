Feature: Agregar productos al carrito de compras

#El Background se ejecuta antes de cada escenario, validando el login exitoso
  Background:
    Given el usuario abre la página de login
    When ingresa usuario "standard_user" y contraseña "secret_sauce"
    Then debería ver el inventario de productos

  Scenario Outline: Usuario agrega productos al carrito
    When agrega los siguientes productos al carrito:
    | producto                 |
    | Sauce Labs Backpack      |
    | Sauce Labs Bike Light    |
    | Sauce Labs Bolt T-Shirt  |
    | Sauce Labs Fleece Jacket |
    Then el carrito debería mostrar la <cantidad> de productos agregados

  Examples:
  | cantidad |
  | 4        |

  Scenario: Usuario ingresa al carrito y valida los productos agregados
    When agrega los siguientes productos al carrito:
    | producto                 |
    | Sauce Labs Backpack      |
    | Sauce Labs Bike Light    |
    | Sauce Labs Bolt T-Shirt  |
    | Sauce Labs Fleece Jacket |
    And el usuario ingresa al carrito de compras
    Then debería ver los productos listados en el carrito:
    | producto                 |
    | Sauce Labs Backpack      |
    | Sauce Labs Bike Light    |
    | Sauce Labs Bolt T-Shirt  |
    | Sauce Labs Fleece Jacket |
