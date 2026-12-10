<div align="center">

# StockTech

### Inventario, ventas y facturación en un solo sistema

**Sistema de gestión comercial para la Ferretería La Bendición de Dios**

[![Estado](https://img.shields.io/badge/ESTADO-EN%20CONSTRUCCI%C3%93N-yellow?style=for-the-badge)](#estado-del-proyecto)
[![Angular](https://img.shields.io/badge/ANGULAR-17-DD0031?style=for-the-badge&logo=angular&logoColor=white)](https://angular.io/)
[![Spring Boot](https://img.shields.io/badge/SPRING%20BOOT-4.2.0-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Java](https://img.shields.io/badge/JAVA-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![PostgreSQL](https://img.shields.io/badge/POSTGRESQL-DATABASE-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)](https://www.postgresql.org/)
[![Tailwind CSS](https://img.shields.io/badge/TAILWIND%20CSS-3-06B6D4?style=for-the-badge&logo=tailwindcss&logoColor=white)](https://tailwindcss.com/)

<br/>

> **StockTech** conecta el inventario con las ventas y la facturación.
> Una sola plataforma para saber qué hay, qué se vende y qué se cobra.

</div>

---

## Tabla de contenido

- [Descripción general](#descripción-general)
- [Módulos](#módulos)
- [Arquitectura](#arquitectura)
- [Tecnologías](#tecnologías)
- [Estructura del repositorio](#estructura-del-repositorio)
- [Alcance del primer corte](#alcance-del-primer-corte)
- [Puesta en marcha](#puesta-en-marcha)
- [Estado del proyecto](#estado-del-proyecto)
- [Equipo y contexto académico](#equipo-y-contexto-académico)
- [Documentación](#documentación)
- [Licencia](#licencia)

---

## Descripción general

**StockTech** es un sistema web de gestión comercial pensado para la **Ferretería La Bendición de Dios**. Centraliza el control del inventario, el registro de clientes, la venta de productos y la emisión de facturas, evitando procesos manuales y reduciendo errores en el día a día.

El proyecto está compuesto por dos aplicaciones que trabajan juntas:

| Aplicación | Rol |
| :--- | :--- |
| **Backend** | API REST con las reglas de negocio, seguridad y persistencia de datos. |
| **Frontend** | Interfaz web para que vendedores y gerentes operen el sistema. |

| Dato | Detalle |
| :--- | :--- |
| **Proyecto** | StockTech |
| **Cliente** | Ferretería La Bendición de Dios |
| **Tipo** | Sistema web de gestión comercial |
| **Backend** | Java 21 + Spring Boot 4.2.0 |
| **Frontend** | Angular 17 + Tailwind CSS |
| **Base de datos** | PostgreSQL |
| **Contexto** | Proyecto formativo ADSO · SENA · Ficha 3230489 |

---

## Módulos

StockTech se organiza en módulos independientes que comparten la misma base de datos y la misma experiencia de usuario.

| Módulo | Qué resuelve |
| :--- | :--- |
| **Usuarios y acceso** | Inicio de sesión, control de acceso y roles (Vendedor y Gerente). |
| **Inventario** | Productos, categorías, existencias, entradas, salidas y alertas de stock bajo. |
| **Clientes** | Registro y consulta de clientes con sus datos de contacto e historial. |
| **Ventas** | Punto de venta, detalle de productos, descuento de stock y seguimiento de ingresos. |
| **Facturación** | Facturas asociadas a cada venta, numeración, subtotales, impuestos y totales. |
| **Reportes** | Consultas y resúmenes de ventas e inventario. |
| **Cotizaciones** | Generación de cotizaciones previas a una venta. |

> Los módulos de reportes y cotizaciones forman parte del alcance posterior al primer corte.

---

## Arquitectura

El repositorio sigue una estructura de **monorepo**: backend y frontend viven en el mismo repositorio, pero se desarrollan y despliegan de forma independiente.

| Componente | Tecnología | Responsabilidad |
| :--- | :--- | :--- |
| **Frontend** | Angular | Interfaz de usuario, navegación y consumo de la API. |
| **Backend** | Spring Boot | API REST, lógica de negocio, seguridad y validación. |
| **Base de datos** | PostgreSQL | Almacenamiento relacional de la información. |

El backend aplica una arquitectura por capas:

| Capa | Responsabilidad |
| :--- | :--- |
| **Controladores** | Exponen los endpoints REST y reciben las solicitudes. |
| **Servicios** | Concentran la lógica y las reglas de negocio. |
| **Repositorios** | Acceden a la base de datos mediante Spring Data JPA. |
| **Entidades** | Representan el modelo del dominio y las tablas. |
| **DTO y Validación** | Transportan y validan los datos de entrada y salida. |
| **Seguridad** | Gestionan autenticación, autorización y roles. |

El frontend se organiza por **features**: autenticación, inventario, clientes, ventas, facturación, reportes, cotizaciones y usuarios, compartiendo componentes y servicios comunes.

---

## Tecnologías

### Backend

| Tecnología | Rol |
| :--- | :--- |
| **Java 21** | Lenguaje y base de ejecución |
| **Spring Boot 4.2.0** | Framework principal |
| **Spring Web MVC** | API REST |
| **Spring Data JPA** | Persistencia |
| **Spring Security** | Autenticación y autorización |
| **OAuth2 / SAML 2.0** | Integración con proveedores de identidad |
| **Bean Validation** | Validación de datos |
| **PostgreSQL** | Base de datos relacional |
| **Lombok** | Reducción de código repetitivo |
| **Maven** | Construcción y dependencias |

### Frontend

| Tecnología | Rol |
| :--- | :--- |
| **Angular 17** | Framework de la aplicación web |
| **TypeScript** | Lenguaje del frontend |
| **Tailwind CSS** | Estilos y diseño de la interfaz |
| **RxJS** | Programación reactiva |
| **SweetAlert2** | Diálogos y notificaciones |
| **npm** | Gestión de dependencias |

---

## Estructura del repositorio

```text
stocktech/
├── stocktech-backend-V1/     API REST, lógica de negocio y persistencia
│   ├── src/main/java/        Código fuente y clase principal
│   ├── src/main/resources/   Configuración de la aplicación
│   ├── src/test/java/        Pruebas automatizadas
│   └── pom.xml               Dependencias y build de Maven
│
├── stocktech-frontend/       Aplicación web en Angular
│   ├── src/app/core/         Servicios, guards, interceptores y modelos
│   ├── src/app/features/     Pantallas por módulo
│   ├── src/app/shared/       Componentes y utilidades compartidas
│   └── package.json          Dependencias y scripts de npm
│
└── README.md                 Documentación general del proyecto
```

---

## Alcance del primer corte

La base de datos se entrega completa; el primer corte prioriza los requisitos **Must** y, si el tiempo alcanza, los **Should**.

| RF | Requisito | Prioridad | Primer corte |
| :--- | :--- | :--- | :--- |
| RF-01 | Usuarios y login | Must | Sí |
| RF-02 | Inventario y productos | Must | Sí |
| RF-03 | Clientes | Must | Sí |
| RF-04 | Ventas | Must | Sí |
| RF-05 | Facturación | Should | Si alcanza |
| RF-01 | Roles Vendedor y Gerente | Should | Si alcanza |
| RF-06 | Reportes | Could | No |
| RF-07 | Cotizaciones | Could | No |

**Corte mínimo viable:** login, productos con alerta de stock bajo, clientes y una venta que descuente inventario.

---

## Puesta en marcha

### Requisitos previos

- **JDK 21** o superior.
- **Node.js 18** o superior y **npm**.
- **PostgreSQL 14** o superior.
- **Git**.

### Backend

1. Entra a la carpeta `stocktech-backend-V1`.
2. Crea la base de datos en PostgreSQL y configura las credenciales.
3. Ejecuta `./mvnw spring-boot:run`.
4. La API quedará disponible en el puerto configurado (por defecto `8080`).

| Acción | Comando |
| :--- | :--- |
| Ejecutar en desarrollo | `./mvnw spring-boot:run` |
| Compilar | `./mvnw clean package` |
| Ejecutar pruebas | `./mvnw test` |

### Frontend

1. Entra a la carpeta `stocktech-frontend`.
2. Instala las dependencias con `npm install`.
3. Inicia el servidor con `npm start`.
4. Abre `http://localhost:4200/`.

| Acción | Comando |
| :--- | :--- |
| Ejecutar en desarrollo | `npm start` |
| Compilar para producción | `npm run build` |
| Ejecutar pruebas | `npm test` |

### Configuración

| Variable | Descripción | Ejemplo |
| :--- | :--- | :--- |
| `SPRING_DATASOURCE_URL` | URL de conexión a PostgreSQL | `jdbc:postgresql://localhost:5432/stocktech` |
| `SPRING_DATASOURCE_USERNAME` | Usuario de la base de datos | `stocktech_user` |
| `SPRING_DATASOURCE_PASSWORD` | Contraseña de la base de datos | *(defínela en tu entorno)* |
| `SERVER_PORT` | Puerto de la API | `8080` |

> Las credenciales no deben versionarse. Usa variables de entorno en cada equipo y entorno de despliegue.

---

## Estado del proyecto

- [x] Estructura del repositorio (backend y frontend)
- [x] Backend base con Spring Boot
- [x] Frontend base con Angular
- [ ] Autenticación y roles
- [ ] CRUD de inventario y clientes
- [ ] Registro de ventas y descuento de stock
- [ ] Facturación
- [ ] Reportes y cotizaciones
- [ ] Integración completa backend-frontend
- [ ] Despliegue y monitoreo

---

## Equipo y contexto académico

| Campo | Detalle |
| :--- | :--- |
| **Programa** | Análisis y Desarrollo de Software (ADSO) |
| **Institución** | SENA |
| **Ficha** | 3230489 |
| **Integrantes** | Juan Sebastian Morales Cardona · Luis Alonso Cely Arias |
| **Cliente** | Ferretería La Bendición de Dios |

StockTech nace como proyecto formativo con el objetivo de aplicar buenas prácticas de ingeniería de software en un caso real: la gestión eficiente de inventarios, ventas y facturación.

---

## Documentación

- [Backend · README técnico](stocktech-backend-V1/README.md)
- [Frontend · README técnico](stocktech-frontend/README.md)
- [Sistema de diseño del frontend](stocktech-frontend/docs/sistema-diseno.md)

---

## Licencia

Proyecto de carácter **académico y educativo**. Para usos comerciales o distribución, consulta previamente con el equipo de StockTech.

---

<div align="center">

**StockTech** — menos incertidumbre, más control sobre tu inventario, tus ventas y tu facturación.

</div>
