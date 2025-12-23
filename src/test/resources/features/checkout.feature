@checkout
  Feature: Proceso de compra

    Background:
      Given el usuario esta con credenciales validas

    Scenario: Completar compra existosamente
      Given el usuario ya cuenta con productos en el carrito
      When ingresa al checkout
      And ingresa datos de envio
      And confirma la compra
      Then deberia ver el mensaje de compra existosa

    Scenario: Carrito vacio no permite checkout
      Given que el usuario tiene el carrito vacio
      When intenta proceder al checkout
      Then deberia ver mensaje de carrito vacio

    Scenario: Compra fallida por falta de direccion de envio
      Given el usuario ya cuenta con productos en el carrito
      When ingresa al checkout
      And ingresa datos de envio
      And elimina la direccion de envio
      And confirma la compra
      Then aparece mensaje de error
