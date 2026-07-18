# Mobile UI Automation Demo Reto Tecnico

## Descripción
Proyecto de automatización Mobile Reto tecnico CSB 2026 en **Java + Appium + Serenity BDD + Screenplay + Cucumber + Gradle**.

## Stack
- Java
- Gradle
- Appium
- Serenity BDD
- Screenplay Pattern
- Cucumber (Gherkin)
- JUnit

## Estructura

```text

├── appiumexecute/
│   └── android.conf
├── build/
├── gradle/
├── src/
│   ├── main/java/com/co/demomobile/retotecnico/
│   │   ├── exceptions/
│   │   ├── models/
│   │   ├── questions/
│   │   ├── tasks/
│   │   ├── userinterfaces/
│   │   │   ├── LoginPage
│   │   │   ├── CatalogPage
│   │   │   └── BuyProductPage
│   │   └── utils/
│   └── test/
│       ├── java/com/co/demomobile/retotecnico/
│       │   ├── runners/
│       │   └── stepdefinitions/
│       └── resources/features/
│           ├── authentication/
│           ├── buyproduct/
│           ├── catalog/
│           └── login/
├── build.gradle
├── serenity.properties
└── README.md
```

## Arquitectura
- **Tasks:** acciones de negocio.
- **Questions:** validaciones.
- **UserInterfaces:** localizadores.
- **StepDefinitions:** mapeo Gherkin.
- **Runners:** ejecución.
- **Features:** escenarios.

## appiumexecute/android.conf

```properties
# Configuración utilizada por Gradle durante la ejecución.
# Ejemplo de contenido:

webdriver.driver=appium

appium.platformName=Android
appium.automationName=UiAutomator2
appium.deviceName=Android
appium.app=
appium.noReset=false
appium.fullReset=false

# URL servidor Appium
appium.hub=http://127.0.0.1:4723/
```

> Los valores de `app`, `deviceName` deben ajustarse según el ambiente.

## Ejecución

### E2E Buy Product

```bash
./gradlew test -Dproperties="appiumexecute/android.conf" -Dcucumber.filter.tags="@BuyProduct" aggregate --info
```

### Regresión

```bash
./gradlew test -Dproperties="appiumexecute/android.conf" -Dcucumber.filter.tags="@regresion" aggregate --info
```

## Reportes

Serenity genera el reporte al ejecutar `aggregate`.


