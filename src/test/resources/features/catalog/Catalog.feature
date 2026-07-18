#language: es

Característica: catalogo en la aplicación de prueba
  Como usuario de demo app
  Quiero consultar los productos del catalogo
  Para visualizar el detalle de cada producto

  @consultProducts @regresion
  Escenario: Verificar productos en el catalogo
    Dado inicio la aplicación demo
    Cuando realizo login con usuario "bob@example.com" y contraseña "10203040"
    Entonces debería ver los productos del catalogo

  @DetaillProduct @regresion
  Escenario: Verificar el detalle de un producto en el catalogo
    Dado inicio la aplicación demo
    Cuando realizo login con usuario "bob@example.com" y contraseña "10203040"
    Y cuando ingreso al detalle del producto
    Entonces debería ver la descripcion del producto
