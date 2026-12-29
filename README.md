# Automatización de pruebas: transferencias bancarias (ParaBank)

Proyecto de práctica de automatización con enfoque BDD.

## Tecnologías
- Java 17
- Selenium WebDriver
- Cucumber (Gherkin)
- Maven
- Eclipse IDE

## Escenarios
- Transferencia NEFT
- Transferencia RTGS
- Transferencia dentro del mismo banco

## Estructura
Dentro de `cucumberFramework/src/test/java`:
- `com.vinothqa.bankingfeaturefiles`: features y hooks
- `Parabank.stepdefinition`: definición de los pasos
- `Parabank.runnerfile`: ejecución de las pruebas

## Cómo ejecutar
```bash
git clone https://github.com/KEliana07/PracSelenmjava.git
cd PracSelenmjava/cucumberFramework
mvn test
```

## Autora
Karin Nuñez Almeyda, QA Funcional. ISTQB CTFL.
