# Changelog

## 2026-12-16

### Agregado
* Extensión funcional de exportación del catálogo a CSV (`ExportarCatalogoServlet` en `/exportarCatalogo`) con soporte UTF-8 con BOM y escapado RFC 4180.
* Pruebas unitarias con JUnit 5 y `maven-surefire-plugin:3.2.5` para `ExportarCatalogoServlet` y los validadores (`ValidarFechaSalida`, `ValidarUsuarioNombre`, `ValidarUsuarioPsswd`).
* Documentación del proyecto en `README.md` y `CHANGELOG.md`.

### Cambiado
* Migración del proyecto de JSF 2.0 / Java EE a Java 17, Jakarta EE (`jakarta.*`), CDI y Eclipse GlassFish 8.
* Configuración del `pom.xml` para empaquetado WAR con Maven.
* Scripts SQL actualizados en UTF-8 para PostgreSQL (`tiendasw`).
* Corrección de rutas de imágenes y recursos en vistas y plantillas Facelets.
* En `ExportarCatalogoServlet`, se forzó `Locale.US` al formatear precios para mantener punto decimal en CSV.

### Corregido
* Sincronización de sesión en `LoginJB.java` inyectando el bean CDI `Identificado` con `@Inject` para habilitar los botones administrativos (**Agregar**, **Modificar**, **Eliminar**) en `consultarCatalogo.xhtml`.
* Flujo de cierre de sesión (`logout()`) limpiando el usuario (`oIdentificado.setUsuario(null