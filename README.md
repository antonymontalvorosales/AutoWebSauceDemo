# Playwright Cucumber POM

Este proyecto es un framework de automatización de pruebas utilizando Playwright, Cucumber y el patrón Page Object Model (POM) para probar el sitio web SauceDemo (https://www.saucedemo.com/).

## Prerrequisitos

- Java 17 o superior
- Maven 3.6 o superior (descargará automáticamente las dependencias: Cucumber, JUnit, Playwright)
- Node.js (opcional, Playwright maneja la instalación de navegadores automáticamente)

## Configuración

1. Clona el repositorio.
2. Navega al directorio del proyecto: `cd playwright-cucumber-pom`
3. Ejecuta `mvn clean install` para descargar dependencias y preparar el proyecto.

## Estructura del Proyecto

- `src/main/java/pages/`: Clases de páginas (POM)
- `src/test/java/runners/`: Runner de Cucumber (TestRunner.java)
- `src/test/java/steps/`: Definiciones de pasos (step definitions)
- `src/test/java/hooks/`: Hooks de Cucumber
- `src/test/resources/features/`: Archivos .feature de Cucumber
- `src/test/resources/config/`: Archivos de configuración

## Ejecutar las Pruebas

Para ejecutar las pruebas de Cucumber:

```bash
mvn test
```

Esto ejecutará el `TestRunner` que buscará los archivos `.feature` en `src/test/resources/features` y usará los pasos en los paquetes `steps` y `hooks`.

Los reportes se generan en `target/cucumber-report.html`.
