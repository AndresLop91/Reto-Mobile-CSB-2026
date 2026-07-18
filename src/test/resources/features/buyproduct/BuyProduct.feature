#language: es

Característica: flujo completo realizar compra de un producto
  Como usuario de demo app
  Quiero realizar la compra de un producto
  Para verificar un flujo completo en la aplicacion

  @BuyProduct @regresion
  Escenario: realizar compra de un producto
    Dado inicio la aplicación demo
    Cuando realizo login con usuario "bob@example.com" y contraseña "10203040"
    Y cuando ingreso al detalle del producto
    Y realizo la compra de un producto
    Entonces debería ver el mensaje de compra exitosa
