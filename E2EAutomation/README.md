# Automatización E2E (Screenplay

Este repositorio contiene lo imprescindible para empezar a trabajar con Selenium, sus diferentes dependencias y las carpetas de arquetipos
para gestionar el patrón de diseño «screenplay».

## Framework y Tecnologias 🖥️
1. Java 17
    - [Download Java 17 LTS](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
3. Gradle 8.0
    - [Download Gradle 8.0](https://gradle.org/next-steps/?version=8.0&format=bin)
5. Selenium
6. SerenityBDD Screenplay
7. Cucumber


## Prerrequisitos  📋
### Web Driver
1. En los siguientes enlaces puedes descargar los controladores para la ejecución automatizada de pruebas. Puedes utilizar el controlador que necesites según el navegador.
    * Chrome: https://chromedriver.chromium.org/downloads
    * Firefox: https://github.com/mozilla/geckodriver/releases
    * Microsoft Edge: https://developer.microsoft.com/en-us/microsoft-edge/tools/webdriver/

Una vez descargado el controlador, debes añadirlo a la carpeta llamada **drivers**
**Recuerda actualizar tu navegador a la última versión.**

2. Clonar el repositorio.
3. Asegurar que las variables de entorno de Java y Gradle estén configuradas.
4. Asegurarse de tener los permisos de ejecución en el wrapper de Gradle:
   chmod +x gradlew (Solo en Linux/macOS).
5. Ejecutar los tests desde la terminal utilizando Gradle:
    * Para ejecutar todos los escenarios:
      ./gradlew test
    * Para ejecutar un Runner específico (ej. Runner):
      ./gradlew test -Dcucumber.options="classpath:com/automation/e2e/runners/Runner.java"
    * Para generar el reporte detallado de Serenity:
      ./gradlew aggregate
6. Visualizar el reporte:
   Abrir el archivo generado en: target/site/serenity/index.html