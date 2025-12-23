@catalogo
Feature: Catalogo de productos
  Como usuario de la aplicacion
  Quiero visualizar y buscar productos
  Para seleccionar el producto deseado

  Scenario: Ver lista de productos
    Given que el usuario esta logueado en la aplicacion
    When navega al catalogo de productos
    Then deberia ver la lista de productos disponibles

  Scenario: Buscar producto por nombre
    Given que el usuario esta logueado en la aplicacion
    When busca el producto "Laptop"
    Then deberia ver productos que contengan "Laptop"

  Scenario: Filtrar productos por categoria
    Given que el usuario esta logueado en la aplicacion
    When filtra productos por la categoria "Electrónica"
    Then deberia ver solo productos de la categoria "Electrónica"