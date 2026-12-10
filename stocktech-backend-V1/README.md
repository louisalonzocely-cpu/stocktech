<div align="center">

# StockTech

### Inventario, ventas y facturación en un solo lugar

**Backend robusto para gestionar productos, existencias, ventas y facturación.**

[![Estado](https://img.shields.io/badge/ESTADO-EN%20DESARROLLO-yellow?style=for-the-badge)](#roadmap)
[![Java](https://img.shields.io/badge/JAVA-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/SPRING%20BOOT-4.2.0-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/POSTGRESQL-DATABASE-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)](https://www.postgresql.org/)
[![Maven](https://img.shields.io/badge/MAVEN-BUILD-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org/)

<br/>

> **StockTech** conecta tu inventario con tus ventas y tu facturación.
> Productos, existencias, clientes, ventas y facturas, todo bajo una API segura y escalable.

</div>

---

## Tabla de contenido

- [Descripción general](#descripción-general)
- [Módulos](#módulos)
- [Características](#características)
- [Stack tecnológico](#stack-tecnológico)
- [Arquitectura](#arquitectura)
- [Seguridad](#seguridad)
- [Requisitos previos](#requisitos-previos)
- [Puesta en marcha](#puesta-en-marcha)
- [Configuración](#configuración)
- [Estructura del proyecto](#estructura-del-proyecto)
- [Roadmap](#roadmap)
- [Contribución](#contribución)
- [Contexto académico](#contexto-académico)
- [Licencia](#licencia)

---

## Descripción general

**StockTech** es la base de un sistema de gestión comercial pensado para pequeñas y medianas empresas que necesitan controlar su inventario, registrar sus ventas y emitir su facturación desde un mismo lugar. Saber qué hay, cuánto se vende y qué se factura deja de ser un problema cuando todo está conectado.

Este repositorio corresponde a la **primera versión (V1) del backend** y se encuentra en construcción activa. La arquitectura ya está preparada para crecer de forma ordenada: API REST, persistencia relacional, validación de datos y seguridad desde el primer día.

| Dato | Detalle |
| :--- | :--- |
| **Proyecto** | StockTech Backend |
| **Versión** | 0.0.1-SNAPSHOT |
| **Tipo** | API REST |
| **Lenguaje** | Java 21 |
| **Framework** | Spring Boot 4.2.0 |
| **Base de datos** | PostgreSQL |
| **Build** | Maven (wrapper incluido) |
| **Módulos** | Inventario · Ventas · Facturación |

---

## Módulos

StockTech integra tres módulos que trabajan como un solo sistema: lo que entra al inventario se puede vender, y cada venta se convierte en una factura.

| Módulo | Qué resuelve |
| :--- | :--- |
| **Inventario** | Productos, categorías, proveedores, existencias, entradas, salidas y alertas de stock bajo. |
| **Ventas** | Registro de clientes y ventas, detalle de productos vendidos, descuento de stock y seguimiento de ingresos. |
| **Facturación** | Generación de facturas asociadas a cada venta, numeración, cálculo de subtotales, impuestos y totales, y control de su estado. |

> Una venta descuenta existencias; una factura deja constancia de lo cobrado. Todo queda trazado.

---

## Características

La arquitectura de StockTech está diseñada para soportar:

- **Gestión de productos** con información centralizada y consistente.
- **Control de existencias** mediante entradas, salidas y ajustes de inventario.
- **Alertas de stock bajo** para anticipar el reabastecimiento.
- **Organización por categorías y proveedores** para un catálogo ordenado.
- **Gestión de clientes** con sus datos de contacto y su historial de compras.
- **Registro de ventas** con detalle de productos, cantidades y precios.
- **Descuento automático de stock** al confirmar cada venta.
- **Facturación** con generación de facturas, numeración y control de estado.
- **Cálculo de subtotales, impuestos y totales** en cada operación.
- **Trazabilidad completa** entre inventario, venta y factura.
- **Validación de datos** en cada solicitud, evitando información corrupta.
- **API REST** clara, predecible y fácil de consumir desde cualquier cliente.
- **Seguridad integrada** con autenticación y autorización por roles.
- **Persistencia confiable** sobre PostgreSQL con Spring Data JPA.
- **Código mantenible** gracias a Lombok y una separación limpia de responsabilidades.

---

## Stack tecnológico

| Tecnología | Rol en el proyecto |
| :--- | :--- |
| **Java 21** | Lenguaje principal y base de ejecución |
| **Spring Boot 4.2.0** | Framework y configuración automática |
| **Spring Web MVC** | Exposición de la API REST |
| **Spring Data JPA** | Persistencia y acceso a datos |
| **Spring Security** | Autenticación y autorización |
| **OAuth2 Client** | Integración con proveedores de identidad |
| **SAML 2.0** | Inicio de sesión federado empresarial |
| **Bean Validation** | Validación declarativa de datos |
| **PostgreSQL** | Base de datos relacional |
| **Lombok** | Reducción de código repetitivo |
| **Maven** | Gestión de dependencias y compilación |

---

## Arquitectura

StockTech sigue una arquitectura por capas, pensada para que cada parte del sistema tenga una única responsabilidad y pueda evolucionar sin afectar a las demás.

| Capa | Responsabilidad |
| :--- | :--- |
| **Controladores** | Exponen los endpoints REST y reciben las solicitudes |
| **Servicios** | Concentran la lógica y las reglas de negocio |
| **Repositorios** | Acceden a la base de datos mediante Spring Data JPA |
| **Entidades** | Representan el modelo del dominio y las tablas |
| **DTO y Validación** | Transportan y validan los datos de entrada y salida |
| **Seguridad** | Gestionan autenticación, autorización y roles |

Esta separación facilita las pruebas, el mantenimiento y la incorporación de nuevas funcionalidades sin romper lo existente.

---

## Seguridad

La seguridad no es un añadido: forma parte del núcleo del proyecto.

- Autenticación y autorización con **Spring Security**.
- Integración con **OAuth2** para proveedores de identidad modernos.
- Soporte para **SAML 2.0** en entornos empresariales.
- Validación estricta de las entradas para reducir riesgos.
- Control de acceso por roles para proteger la información del inventario, las ventas y la facturación.

---

## Requisitos previos

Antes de ejecutar el proyecto, asegúrate de contar con:

- **Java Development Kit (JDK) 21** o superior.
- **PostgreSQL 14** o superior en ejecución.
- **Git** para el control de versiones.
- **Maven** (opcional, el proyecto incluye el wrapper `mvnw`).

---

## Puesta en marcha

1. **Clona el repositorio** en tu máquina local.
2. **Crea la base de datos** de StockTech en PostgreSQL.
3. **Configura las credenciales** de conexión (ver la sección [Configuración](#configuración)).
4. **Ejecuta la aplicación** con el wrapper de Maven incluido: `./mvnw spring-boot:run`.
5. **Verifica el arranque** en la consola; la API quedará disponible en el puerto configurado.

Comandos útiles durante el desarrollo:

| Acción | Comando |
| :--- | :--- |
| Ejecutar en desarrollo | `./mvnw spring-boot:run` |
| Compilar el proyecto | `./mvnw clean package` |
| Ejecutar las pruebas | `./mvnw test` |
| Limpiar artefactos | `./mvnw clean` |

---

## Configuración

La aplicación se configura mediante variables de entorno o el archivo de propiedades de Spring. Los valores sensibles **nunca** deben versionarse en el repositorio.

| Variable | Descripción | Ejemplo |
| :--- | :--- | :--- |
| `SPRING_DATASOURCE_URL` | URL de conexión a PostgreSQL | `jdbc:postgresql://localhost:5432/stocktech` |
| `SPRING_DATASOURCE_USERNAME` | Usuario de la base de datos | `stocktech_user` |
| `SPRING_DATASOURCE_PASSWORD` | Contraseña de la base de datos | *(defínela en tu entorno)* |
| `SERVER_PORT` | Puerto donde escucha la API | `8080` |

> Mantén las credenciales fuera del control de versiones y utiliza variables de entorno en cada entorno de despliegue.

---

## Estructura del proyecto

| Ruta | Contenido |
| :--- | :--- |
| `src/main/java` | Código fuente de la aplicación y clase principal |
| `src/main/resources` | Configuración, propiedades y recursos |
| `src/test/java` | Pruebas automatizadas |
| `pom.xml` | Dependencias, plugins y configuración de Maven |
| `mvnw` / `mvnw.cmd` | Wrapper de Maven para Linux/macOS y Windows |
| `.github` | Automatizaciones y configuración de integración |
| `target` | Artefactos generados por la compilación *(no versionado)* |

---

## Roadmap

- [x] Configuración base del proyecto con Spring Boot
- [x] Dependencias de persistencia, seguridad, validación y web
- [x] Conexión preparada para PostgreSQL
- [ ] Modelo de dominio (productos, categorías, proveedores, clientes, movimientos, ventas y facturas)
- [ ] CRUD completo de productos e inventario
- [ ] Registro de entradas, salidas y ajustes de stock
- [ ] Alertas automáticas de stock mínimo
- [ ] Gestión de clientes
- [ ] Registro de ventas con detalle de productos
- [ ] Descuento automático de stock al confirmar una venta
- [ ] Generación y numeración de facturas
- [ ] Cálculo de subtotales, impuestos y totales
- [ ] Reportes de ventas y facturación
- [ ] Autenticación con JWT y roles de usuario
- [ ] Documentación interactiva con OpenAPI / Swagger
- [ ] Pruebas unitarias e integración
- [ ] Contenerización con Docker
- [ ] Despliegue y monitoreo

---

## Contribución

Las contribuciones son bienvenidas y ayudan a que StockTech crezca.

1. Crea una rama para tu funcionalidad o corrección.
2. Mantén un código limpio, legible y coherente con el estilo del proyecto.
3. Añade o actualiza las pruebas cuando corresponda.
4. Abre un *pull request* describiendo claramente el cambio y su propósito.

---

## Contexto académico

StockTech nace como proyecto formativo del programa **Análisis y Desarrollo de Software (ADSO)** del **SENA**. Su objetivo es aplicar buenas prácticas de ingeniería de software en un caso real: la gestión eficiente de inventarios, ventas y facturación.

---

## Licencia

Proyecto de carácter **académico y educativo**. Para usos comerciales o distribución, consulta previamente con el equipo de StockTech.

---

<div align="center">

**StockTech** — menos incertidumbre, más control sobre tu inventario, tus ventas y tu facturación.

</div>
