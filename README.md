# 🧩 denaCommonDataAPIClasses

## Resumen del modelo de datos

El catálogo contiene **17 entradas**, definidas en
[DN00DataTypeEnum.java](denaCommonDataAPIModelClasses/src/main/java/dena/api/data/model/DN00DataTypeEnum.java).
Cuando un dato genérico tiene sentido por sí mismo, su clase base es concreta y
se puede instanciar. Las especializaciones heredan los campos comunes y añaden
los propios. Pagos es una excepción: su base es abstracta y no existe un pago
genérico independiente.

### Catálogo, módulos e identificadores de marshaller

La última columna muestra el identificador almacenado en el enumerado y el valor
`as` de `@MarshallType` del modelo.

| Enumerado | Descripción del dato | Módulo Java | Identificador marshaller |
|---|---|---|---|
| `ADMINISTRATIVE_NOTICE` | Notificación o aviso administrativo dirigido a una persona. | `denaCommonDataAPIAdministrativeNoticeModelClasses` | `administrativeNotice` |
| `ADMINISTRATIVE_RECORD` | Expediente asociado a un procedimiento administrativo. | `denaCommonDataAPIAdministrativeServicesModelClasses` | `administrativeServiceProcedureRecord` |
| `ADMINISTRATIVE_LEDGER` | Datos de un libro o registro administrativo. | `denaCommonDataAPIAdministrativeLedgerModelClasses` | `administrativeLedger` |
| `SCHEDULE` | Elemento de agenda: recordatorio o cita. | `denaCommonDataAPIScheduleModelClasses` | `scheduleItem` |
| `ECONOMIC_BENEFIT` | Prestación o ayuda económica concedida a una persona. | `denaCommonDataAPIEconomicBenefitModelClasses` | `economicBenefit` |
| `PERSON_DATA` | Datos de contacto y cuentas bancarias de una persona. | `denaCommonDataAPIPersonDataModelClasses` | `personData` |
| `PERSON_MEDICAL_DATA` | Datos personales ampliados con tarjeta sanitaria, seguro, médico y centro. | `denaCommonDataAPIPersonDataModelClasses` | `personMedicalData` |
| `PERSON_CREDENTIAL` | Acreditación personal, como un carné o una licencia. | `denaCommonDataAPIPersonCredentialModelClasses` | `personCredential` |
| `PERSON_CREDENTIAL_FOR_BASQUE_LANGUAGE_DEGREE` | Acreditación del nivel de euskera y su entidad certificadora. | `denaCommonDataAPIPersonCredentialModelClasses` | `personCredentialForBasqueLanguageDegree` |
| `PERSON_ENROLLMENT` | Datos comunes de una inscripción o matrícula. | `denaCommonDataAPIPersonEnrollmentModelClasses` | `personEnrollment` |
| `PERSON_ACADEMIC_ENROLLMENT` | Matrícula de estudios con año académico y nivel. | `denaCommonDataAPIPersonEnrollmentModelClasses` | `personAcademicEnrollment` |
| `ADMINISTRATIVE_PERSON_REGISTER` | Inscripción genérica de una persona en un registro administrativo. | `denaCommonDataAPIAdministrativePersonRegisterModelClasses` | `administrativePersonRegister` |
| `ADMINISTRATIVE_PERSON_REGISTER_FOR_HOUSING_PEV` | Inscripción vinculada a la prestación de vivienda (PEV). | `denaCommonDataAPIAdministrativePersonRegisterModelClasses` | `administrativePersonRegisterForHousingPEV` |
| `ADMINISTRATIVE_PERSON_REGISTER_FOR_LAST_WILL` | Inscripción en el registro de últimas voluntades. | `denaCommonDataAPIAdministrativePersonRegisterModelClasses` | `administrativePersonRegisterForLastWill` |
| `ADMINISTRATIVE_PERSON_REGISTER_FOR_REVISION_PEV` | Aviso de próxima revisión PEV con fechas de inicio y fin. | `denaCommonDataAPIAdministrativePersonRegisterModelClasses` | `administrativePersonRegisterForRevisionPEV` |
| `PAYMENT_ONE_OFF_PAYMENT` | Pago puntual con importes, fechas y datos de cobro. | `denaCommonDataAPIPaymentModelClasses` | `oneOffPayment` |
| `PAYMENT_DIRECT_DEBIT_PAYMENT` | Pago domiciliado con próximos cargos, historial y estado. | `denaCommonDataAPIPaymentModelClasses` | `directDebitPayment` |

### Bases y especializaciones

| Base Java | ¿Instanciable? | Clases que heredan directamente de ella |
|---|---|---|
| `DN00PersonData` | Sí | `DN00PersonMedicalData` |
| `DN00PersonCredential` | Sí | `DN00PersonCredentialForBasqueLanguageDegree` |
| `DN00PersonEnrollmentBase` | Sí | `DN00PersonAcademicEnrollment` |
| `DN00AdministrativePersonRegisterEntryBase` | Sí | `DN00AdministrativePersonRegisterForHousingPEV`, `DN00AdministrativePersonRegisterForLastWill`, `DN00AdministrativePersonRegisterForRevisionPEV` |
| `DN00PaymentDataExchangedBase` | No, abstracta | `DN00OneOffPayment`, `DN00DirectDebitPayment` |

Las bases técnicas `DN00DENADataExchangedObjectBase` y
`DN00DENADataExchangedNOTIdentifiedObject` siguen siendo abstractas y pertenecen a
`denaCommonDataAPIModelClasses`, junto con el enumerado y los ID/OID.
Notificaciones, expedientes, agenda, prestaciones económicas y libros
administrativos tienen modelos concretos sin especializaciones en estas fuentes.

### Campos específicos

- **Datos personales:** la base mantiene contacto y cuentas bancarias por composición.
- **Datos médicos:** `DN00PersonMedicalData` hereda lo común y añade `medicalPassId`
  (tarjeta sanitaria individual), `medicalInsuranceId` (seguro médico),
  `doctorFullName` (médico asignado) y `medicalCenterGeoPosition` (ubicación del centro).
  No incluye diagnósticos, tratamientos ni historial clínico.
- **Credencial de euskera:** nivel CEFR (`CEFRTier`) y entidad certificadora
  (`certifyingEntityByLanguage`).
- **Matrícula académica:** `academicYear` y `levelByLanguage`.
- **Registros de personas:** vivienda PEV y últimas voluntades no añaden campos;
  revisión PEV añade `startDate` y `endDate`.
- **Pagos:** el puntual añade importes, fechas, esquema y datos del pago; el
  domiciliado añade domiciliación, próximo cargo, historial y estado.
  El puntual conserva además `typeId="payment"`, distinto de `as="oneOffPayment"`.

### Estado y cambios de contrato

- `ADMINISTRATIVE_REGISTER` está retirado y sustituido por `ADMINISTRATIVE_LEDGER`.
- La familia de credenciales usa `PERSON_CREDENTIAL` en el enumerado,
  `personCredential...` en serialización, y `DN00PersonCredentialID` y
  `DN00PersonCredentialOID` como identificadores Java. Los nombres anteriores
  se han retirado sin alias.
- `personEnrollment` identifica la matrícula genérica; la académica usa
  `personAcademicEnrollment`.
- El bloque anidado `personData.medicalData` se ha retirado: los datos médicos se
  intercambian como `personMedicalData`, con los campos médicos directamente en
  el objeto y los campos comunes heredados.
- Los productores, consumidores y registros externos de serialización deben
  migrar de forma coordinada a estos contratos. Pagos conserva su contrato original.

Los módulos modificados se han compilado localmente con el perfil Maven `default`.
Las comprobaciones de identificadores y anotaciones de credenciales, y de herencia
y campos de la especialización médica, han pasado.

## 📘 Descripción funcional

El módulo **`denaCommonDataAPIClasses`** forma parte del ecosistema **DENA** y define las **clases base de modelado de datos**, **identificadores comunes** y **utilidades de validación** compartidas por todos los dominios funcionales del sistema (*records*, *procedures*, *services*, *states*, etc.).

Su propósito es establecer una **capa común, estable y reutilizable** sobre la que se construyen los modelos de dominio, asegurando **coherencia en validación, identificación y estructura de datos** en toda la plataforma DENA.

Este módulo constituye el **núcleo de modelado de datos** de DENA, actuando como dependencia base para los módulos de modelo y API de dominio.

---

## ⚙️ Componentes principales

| Clase / Paquete | Descripción |
|------------------|-------------|
| **`interfaces.dena.common.api.data.services.DN00ModelDataBaseInterface`** | Interfaz base para todos los modelos DENA. Define el contrato `boolean validate()` que deben implementar todas las entidades. |
| **`dena.common.api.data.interfaces.services.DN00ServiceBaseModelInterface`** | Clase abstracta para modelos de servicio. Contiene identificadores, nombres, URLs y validación básica. |
| **`dena.api.model.data.base.oids.DN00ServiceID`** | Identificador único de servicio. Extiende `OIDBaseMutable<String>` (R01F) y proporciona constructores y factorías. |
| **`dena.api.data.services.procedures.interfaces.DN00ProcedureBaseModelInterface`** | Clase abstracta para modelos de procedimiento. Incluye identificadores, nombres, URLs y validación genérica. |
| **`dena.api.model.data.base.oids.DN00ProcedureID`** | Identificador único de procedimiento. Basado en `OIDBaseMutable<String>`, con factorías `forId` y `valueOf`. |
| **`dena.api.data.services.procedures.interfaces.DN00StatusBaseModelInterface`** | Clase abstracta para modelos de estado. Gestiona el identificador `DN00StateID` y su validación. |
| **`dena.api.model.data.base.oids.DN00StatusID`** | Identificador único de estado. Extiende `OIDBaseMutable<String>` y permite serialización y compatibilidad con R01F. |
| **`utils.dena.common.api.data.services.DN01ValidationUtils`** | Conjunto de utilidades de validación: comprobación de cadenas vacías, URLs HTTP/HTTPS y fechas ISO flexibles. |

---

## 📦 Dependencias

### Principales

| Librería | Versión | Propósito |
|----------|---------|----------|
| **R01F Framework** | `R01F-BASE-VERSION` | Framework base con `OIDBaseMutable`, `LanguageTexts` y utilidades |
| **Lombok** | `1.18.34` | Simplificación de código con anotaciones (`@Getter`, `@Setter`, `@Accessors`) |
| **Java** | `21` | Versión mínima requerida del JDK |
| **JUnit 5** | `5.x` | Framework de pruebas unitarias |

### Dependencias DENA

| Módulo | Versión | Descripción |
|--------|---------|-------------|
| `denaCommonAPIModelClasses` | `DENA-COMMON-API-VERSION` | Clases base y utilidades comunes del ecosistema DENA |
| `r01fModelClasses` | `R01F-BASE-VERSION` | Clases modelo del framework R01F |
| `r01fBaseClasses` | `R01F-BASE-VERSION` | Clases base del framework R01F |

### Maven Plugins

| Plugin | Versión | Propósito |
|--------|---------|----------|
| `maven-compiler-plugin` | `3.8.1` | Compilación de fuentes Java 21 |
| `maven-surefire-plugin` | `3.0.0-M3` | Ejecución de tests unitarios |
| `flatten-maven-plugin` | `1.1.0` | Gestión de versiones con `${revision}` |
| `build-helper-maven-plugin` | `1.7` | Inclusión de recursos adicionales |

### Repositories

- **Maven Central** → Dependencias públicas estándar
- **Spring Milestones** → Dependencias de Spring Framework
- **EJIE Nexus** → Artefactos internos DENA y R01F
  - `in-house-80-app-releases`
  - `in-house-80-app-snapshots` 
  - `in-house-80-app-group`

---

## 🧱 Dependencias principales

- **R01F Framework** → Proporciona `OIDBaseMutable`, `LanguageTexts` y `WebLinkCollection`.
- **Lombok** → Simplifica el código mediante anotaciones (`@Getter`, `@Setter`, `@Accessors`).
- **Java 21** → Compatibilidad con el stack tecnológico actual de DENA.
- **JUnit 5** → Framework de pruebas unitarias conforme al estándar DENA.

---

## 🧩 Relación con otros módulos

| Módulo relacionado | Uso |
|---------------------|-----|
| **`denaRecordAPIModelClasses`** | Extiende las clases base (`DN00ModelDataBase`, `DN00ServiceBaseModel`, `DN00StateBaseModel`) para definir los modelos de registros. |
| **`denaCommonSecurityAPIModelClasses`** | Reutiliza el patrón de modelado y validación genérico. |
| **`denaProcedureAPIModelClasses`** | Construye los modelos de procedimiento sobre esta capa común. |

Este módulo se ubica en la **base del ecosistema DENA**, garantizando **uniformidad y mantenibilidad** en todas las APIs de datos.

---

## 🧪 Tests unitarios

El módulo incluye un conjunto completo de pruebas que validan los modelos base y las utilidades de validación.

| Clase test | Cobertura |
|-------------|------------|
| `DN01ValidationUtilsTest` | Verifica `isBlank`, `isValidHttpUrl` y `parseIsoLoose` en distintos escenarios. |
| `DN00ModelDataBaseTest` | Asegura el contrato `validate()` y su implementación. |
| `DN00ServiceIDTest` | Comprueba constructores y factorías (`valueOf`, `forId`) del identificador de servicio. |
| `DN00ServiceBaseModelTest` | Valida comportamiento base del modelo de servicio (`blank`, `null`, `valid`). |
| `DN00ProcedureIDTest` | Comprueba creación y factorías del identificador de procedimiento. |
| `DN00ProcedureBaseModelTest` | Verifica validaciones del modelo base de procedimiento (`id blank/null/valid`). |
| `DN00StateIDTest` | Valida la creación y almacenamiento del identificador de estado. |
| `DN00StateBaseModelTest` | Testea la validación base de modelos de estado. |

**Estándar DENA de testing:**
- Comentarios y nombres de método en inglés.
- Secciones delimitadas con banners (`//////////////////////////////////////////////////////////////////////////////`).
- Estructura *Preparation / Execution / Verification*.
- Sin frameworks de mocking externos.
- Totalmente compatibles con Java 21.

---

## 🧰 Estructura del proyecto

```
denaCommonDataAPIClasses/
│
├── src/
│   ├── main/java/
│   │   └── dena/api/
│   │       ├── common/model/data/
│   │       │   ├── DN00ModelDataBase.java
│   │       │   └── base/
│   │       │       ├── DN00ServiceBaseModel.java
│   │       │       ├── DN00ServiceID.java
│   │       │       ├── DN00ProcedureBaseModel.java
│   │       │       ├── DN00ProcedureID.java
│   │       │       ├── DN00StateBaseModel.java
│   │       │       └── DN00StateID.java
│   │       └── data/services/validation/utils/
│   │           └── DN01ValidationUtils.java
│   ├── test/java/
│   │   └── dena/api/
│   │       ├── common/model/data/
│   │       │   ├── DN00ModelDataBaseTest.java
│   │       │   └── base/
│   │       │       ├── DN00ServiceBaseModelTest.java
│   │       │       ├── DN00ServiceIDTest.java
│   │       │       ├── DN00ProcedureBaseModelTest.java
│   │       │       ├── DN00ProcedureIDTest.java
│   │       │       ├── DN00StateBaseModelTest.java
│   │       │       └── DN00StateIDTest.java
│   │       └── data/services/validation/utils/
│   │           └── DN01ValidationUtilsTest.java
│
└── pom.xml
```

---

## 🧩 Estándar de codificación

- **Comentarios y Javadoc en inglés.**
- **Bloques de sección** claramente delimitados:
  ```
  //////////////////////////////////////////////////////////////////////////////
  //      SECTION
  //////////////////////////////////////////////////////////////////////////////
  ```
- **Nomenclatura DENA:**
    - `DN00*` → Clases y modelos base.
    - `DN01*` → Clases de utilidades y validadores.
- **Prohibido el uso de etiquetas HTML** en comentarios.
- **Tests unitarios** con nombres descriptivos (`shouldBeValid_whenIdIsNonBlank`, `shouldThrowNpe_whenIdIsNull`, etc.).

---

## 🧱 Ejemplos de uso

```java
// Example: Implementing a domain model
public final class MyProcedureModel extends DN00ProcedureBaseModel {
    @Override
    public boolean validate() {
        if (!super.validate()) return false;
        // Add domain-specific rules here
        return true;
    }
}

// Example usage
MyProcedureModel proc = new MyProcedureModel();
proc.set_denaProcedureId(new DN00ProcedureID("PROC-001"));
boolean valid = proc.validate(); // true
```

```java
// Example: Using validation utilities
boolean isBlank = DN01ValidationUtils.isBlank("  ");
boolean validUrl = DN01ValidationUtils.isValidHttpUrl("https://example.com");
Instant instant = DN01ValidationUtils.parseIsoLoose("2024-05-01T12:00:00+02:00");
```

---

## 🧩 Versión

`0.5.20-SNAPSHOT`  
Compilado con **Java 21**.

---