# Automatización API (Karate)



Este repositorio contiene la arquitectura profesional para la automatización de pruebas
de servicios (APIs), utilizando RestAssured, Java y Cucumber para garantizar la calidad 
y validación de los endpoints del sistema.


## Framework y Tecnologias 🖥️

1. Java 17

* [Download Java 17 LTS](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)

2. Gradle 8.0

* [Download Gradle 8.0](https://gradle.org/next-steps/?version=8.0&format=bin)
  
3. RestAssured (Validación de servicios)

4. Cucumber (BDD)

JSON Schema Validation


## Prerrequisitos 📋

1. Clonar el repositorio.

3. Asegurar que las variables de entorno de Java y Gradle estén configuradas.

4. Asegurarse de tener los permisos de ejecución en el wrapper de Gradle:

chmod +x gradlew (Solo en Linux/macOS).

5. Ejecutar los tests desde la terminal utilizando Gradle:

* Para ejecutar todos los escenarios:

./gradlew test


6. Visualizar el reporte:

Todo lo que pase durante la prueba se imprima en tiempo real en la consola,
adicional el reporte se ve en la ruta build/karate-reports/karate-summary.html