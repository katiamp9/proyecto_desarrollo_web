# SOFT W-LEARN Proyecto UII (Migración a Java 17 y GlassFish 8)

Aplicación web de catálogo y administración de software migrada desde un proyecto JSF heredado (2012) a **Java 17**, **Jakarta EE** y **Eclipse GlassFish 8**, conectada a **PostgreSQL**.

## Requisitos

* JDK 17
* Apache Maven 3.8+
* Eclipse GlassFish 8
* PostgreSQL (`tiendasw`)

## Base de datos

Los scripts se encuentran en `scripts/`:

* `scripts/creacion.sql`: creación de tablas e índices.
* `scripts/llenado.sql`: carga inicial de datos (incluye el usuario administrador `admin` / `123456`).

```bash
psql -U postgres -d tiendasw -f scripts/creacion.sql
psql -U postgres -d tiendasw -f scripts/llenado.sql