#language: es

Característica: autenticación en la aplicación de prueba
  Como usuario de demo app
  Quiero realizar la autenticación de un usuario
  Para acceder a las diferentes opciones de la aplicación

  @verificarPantallaLogin @regresion
  Escenario: Verificar pantalla de login
    Dado inicio la aplicación demo
    Cuando navego a la pantalla de login
    Entonces debería ver la pantalla de login

  @LoginExitoso @regresion
  Escenario: Realizar login exitoso en la aplicacion
    Dado inicio la aplicación demo
    Cuando realizo login con usuario "bob@example.com" y contraseña "10203040"
    Entonces debería ver la pantalla de catalogo

  @LoginFallido @regresion
  Escenario: Realizar login con usuario en la aplicacion
    Dado inicio la aplicación demo
    Cuando realizo login con usuario "alice@example.com" y contraseña "10203040"
    Entonces debería ver el mensaje de usuario bloqueado

  @LoginPasswordIncorrect @regresion
  Escenario: Realizar login con contraseña incorrecta en la aplicacion
    Dado inicio la aplicación demo
    Cuando realizo login con usuario "bob@example.com" y contraseña ""
    Entonces debería ver el mensaje de ingresar password

  @Logout @regresion
  Escenario: Realizar logout en la aplicacion
    Dado inicio la aplicación demo
    Cuando realizo login con usuario "bob@example.com" y contraseña "10203040"
    Y realizo logout de la aplicacion
    Entonces debería ver la pantalla de login
