================================================================
  PROYECTO: Prueba E2E Automatizada - SauceDemo
  FRAMEWORK: Serenity BDD + Cucumber + JUnit 4 + Selenium WebDriver
================================================================

1. PREREQUISITOS
----------------------------------------------------------------
Tener instalado y configurado en la maquina local:

  - Sistema Operativo: Windows 10 / Windows 11
  - IDE: IntelliJ IDEA 2023.1 o superior (recomendado)
  - JDK: Java 11 (debe estar configurado en la variable de entorno JAVA_HOME)
  - Maven: 3.8.6 o superior (debe estar en la variable de entorno PATH)
  - Google Chrome: version 114 o superior (instalado en el sistema)
  - Conexion a internet (para acceder a https://www.saucedemo.com/)

  Verificar las versiones con los siguientes comandos:
    java -version
    mvn -version

  Versiones de dependencias principales (gestionadas por Maven):
    - Serenity BDD:      3.6.12
    - Cucumber:          7.11.1
    - Selenium WebDriver (incluido en serenity-core)
    - JUnit:             4.13.2
    - WebDriverManager:  automatico (incluido en serenity-core)


2. COMANDOS DE INSTALACION
----------------------------------------------------------------
a) Clonar o descargar el proyecto en una carpeta local.

b) Desde la raiz del proyecto (donde se encuentra el pom.xml),
   ejecutar el siguiente comando para descargar todas las
   dependencias de Maven:

     mvn install -DskipTests

   Esto descarga serenity-core, serenity-cucumber, cucumber-junit,
   selenium, chromedriver (automatico) y demas librerias necesarias.


3. INSTRUCCIONES PARA EJECUTAR LOS TESTS
----------------------------------------------------------------
a) EJECUTAR LOS TESTS Y GENERAR REPORTE (recomendado):

     mvn clean verify

   Este comando:
     1. Limpia compilados anteriores
     2. Compila el proyecto
     3. Ejecuta el test runner (TestRunner.java)
     4. Genera el reporte HTML de Serenity en: target/site/serenity/

b) EJECUTAR SOLO LOS TESTS (sin reporte Serenity):

     mvn clean test

c) VER EL REPORTE HTML:
   Abrir el siguiente archivo en el navegador:
     target/site/serenity/index.html

   El reporte incluye:
     - Resumen de ejecucion (passed / failed / pending)
     - Capturas de pantalla de cada paso
     - Detalles de cada scenario de Cucumber
     - Estadisticas de tiempo de ejecucion


4. FLUJO DE LA PRUEBA AUTOMATIZADA
----------------------------------------------------------------
El test cubre el siguiente escenario (purchase_flow.feature):

  1. Abrir https://www.saucedemo.com/
  2. Ingresar credenciales: standard_user / secret_sauce
  3. Verificar redireccion a pagina de productos
  4. Agregar el primer producto al carrito (Add to cart)
  5. Agregar el segundo producto al carrito (Add to cart)
  6. Navegar al carrito de compras
  7. Verificar que el carrito tiene 2 productos
  8. Hacer click en "Checkout"
  9. Completar el formulario: First Name, Last Name, Zip Code
  10. Continuar a la vista de resumen del pedido
  11. Finalizar la compra (Finish)
  12. Verificar mensaje de confirmacion: "THANK YOU FOR YOUR ORDER"


5. ESTRUCTURA DEL PROYECTO
----------------------------------------------------------------
  saucedemo-e2e/
  |-- pom.xml
  |-- readme.txt
  |-- conclusiones.txt
  |-- src/
      |-- test/
          |-- java/
          |   |-- com/saucedemo/
          |       |-- pages/           (Page Objects)
          |       |   |-- LoginPage.java
          |       |   |-- ProductsPage.java
          |       |   |-- CartPage.java
          |       |   |-- CheckoutInfoPage.java
          |       |   |-- CheckoutOverviewPage.java
          |       |   |-- OrderConfirmationPage.java
          |       |-- steps/           (Step Definitions Cucumber)
          |       |   |-- PurchaseFlowSteps.java
          |       |-- runners/         (Test Runner)
          |           |-- TestRunner.java
          |-- resources/
              |-- features/
              |   |-- purchase_flow.feature
              |-- serenity.conf


6. INFORMACION ADICIONAL
----------------------------------------------------------------
- El driver de Chrome se descarga automaticamente gracias a
  WebDriverManager incluido en Serenity BDD 3.x.
  No es necesario descargar chromedriver manualmente.

- Para ejecutar en modo headless (sin ventana de navegador),
  cambiar en serenity.conf:
    headless.mode = true

- Si hay problemas de compatibilidad de Chrome, actualizar
  Google Chrome a la ultima version disponible.

- Los reportes de Cucumber tambien se generan en:
    target/cucumber-reports/cucumber.html
    target/cucumber-reports/cucumber.json