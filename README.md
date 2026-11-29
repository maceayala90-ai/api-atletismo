# Sistema de Gestión de Pistas y Torneos de Atletismo

## Descripción de la Aplicación
API RESTful y aplicación web integral desarrollada en **Java con Spring Boot** y **SQL Server (Docker)** para administrar de forma centralizada la infraestructura, los deportistas y las competencias de un complejo de atletismo. 

El sistema permite:
* **Gestión de Infraestructura:** Administrar sedes deportivas, sus pistas (superficie, longitud y andariveles) y controlar las reservas horarias evitando superposiciones.
* **Gestión Deportiva:** Registrar atletas, entrenadores asignados y las distintas disciplinas de pista y campo.
* **Competencias y Resultados:** Organizar torneos por sede, gestionar las inscripciones de atletas por disciplina (con número de dorsal) y registrar las marcas obtenidas y posiciones finales.

---

## Diagrama Entidad-Relación (DER)

### Resumen de Entidades y Relaciones (8 Tablas)
1. **SEDE** (`sedes`): Complejos deportivos donde se ubican las pistas y se realizan los torneos.
2. **PISTA** (`pistas`): Pertenece a una `SEDE` (N:1). Define superficie, longitud en metros y cantidad de andariveles.
3. **DISCIPLINA** (`disciplinas`): Pruebas atléticas (ej. 100m llanos, salto en largo) con su categoría y unidad de medida.
4. **ENTRENADOR** (`entrenadores`): Profesionales a cargo de la preparación de los atletas.
5. **ATLETA** (`atletas`): Deportistas registrados; pueden tener asignado un `ENTRENADOR` (N:1).
6. **TORNEO** (`torneos`): Competencias oficiales organizadas en una `SEDE` (N:1) con fechas de inicio y fin.
7. **INSCRIPCION** (`inscripciones`): Vincula un `ATLETA` (N:1), un `TORNEO` (N:1) y una `DISCIPLINA` (N:1), almacenando dorsal, marca registrada y posición.
8. **RESERVA_PISTA** (`reservas_pista`): Registra turnos de entrenamiento o uso sobre una `PISTA` (N:1), solicitados por un `ATLETA` (N:1) o un `ENTRENADOR` (N:1).

### Diagrama Visual (Mermaid)

```mermaid
erDiagram
    SEDE ||--o{ PISTA : "posee"
    SEDE ||--o{ TORNEO : "aloja"
    ENTRENADOR ||--o{ ATLETA : "entrena"
    TORNEO ||--o{ INSCRIPCION : "incluye"
    ATLETA ||--o{ INSCRIPCION : "participa"
    DISCIPLINA ||--o{ INSCRIPCION : "corresponde_a"
    PISTA ||--o{ RESERVA_PISTA : "se_reserva_en"
    ATLETA ||--o{ RESERVA_PISTA : "solicita"
    ENTRENADOR ||--o{ RESERVA_PISTA : "solicita"

    SEDE {
        bigint id PK
        varchar nombre
        varchar direccion
        varchar ciudad
        varchar telefono
    }

    PISTA {
        bigint id PK
        varchar nombre
        varchar tipo_superficie
        float longitud_metros
        int andariveles
        bigint sede_id FK
    }

    DISCIPLINA {
        bigint id PK
        varchar nombre
        varchar categoria
        varchar unidad_medida
        varchar descripcion
    }

    ENTRENADOR {
        bigint id PK
        varchar nombre
        varchar apellido
        varchar dni
        varchar email
        varchar especialidad
    }

    ATLETA {
        bigint id PK
        varchar nombre
        varchar apellido
        varchar dni
        date fecha_nacimiento
        varchar genero
        varchar nacionalidad
        bigint entrenador_id FK
    }

    TORNEO {
        bigint id PK
        varchar nombre
        date fecha_inicio
        date fecha_fin
        varchar estado
        bigint sede_id FK
    }

    INSCRIPCION {
        bigint id PK
        date fecha_inscripcion
        int dorsal
        varchar marca_registrada
        int posicion
        bigint torneo_id FK
        bigint atleta_id FK
        bigint disciplina_id FK
    }

    RESERVA_PISTA {
        bigint id PK
        date fecha
        time hora_inicio
        time hora_fin
        varchar motivo
        varchar estado
        bigint pista_id FK
        bigint atleta_id FK
        bigint entrenador_id FK
    }
```

## Infraestructura y Base de Datos (Docker + SQL Server)

La persistencia del sistema corre sobre un contenedor **SQL Server 2022** gestionado con Docker Compose (`docker-compose.yml`), lo que garantiza un entorno aislado y reproducible en cualquier equipo.

### Configuración del Contenedor
* **Motor:** Microsoft SQL Server 2022 Developer
* **Base de datos:** `AtletismoDB`
* **Puerto expuesto:** `1433`
* **Persistencia:** Volumen Docker `sqlserver_atletismo_data`

### Pasos para levantar la base de datos desde cero
1. Iniciar el contenedor en segundo plano:
   ```bash
   docker compose up -d
   ```
2. Crear la base de datos inicial `AtletismoDB`:
   ```bash
   docker exec atletismo-sqlserver /opt/mssql-tools18/bin/sqlcmd -S localhost -U sa -P "TuPasswordFuerte123!" -C -Q "CREATE DATABASE AtletismoDB;"
   ```
3. Ejecutar la aplicación Spring Boot (`./mvnw spring-boot:run`) para que **Hibernate** (`ddl-auto=update`) genere automáticamente las **8 tablas**: `atletas`, `disciplinas`, `entrenadores`, `inscripciones`, `pistas`, `reservas_pista`, `sedes` y `torneos`.
---

## API REST y Endpoints (Etapa 4)

Backend estructurado por capas (`repository`, `service`, `controller`, `exception` y `config`) exponiendo operaciones CRUD completas (`GET`, `POST`, `PUT`, `DELETE`) en formato JSON y con CORS habilitado para `/api/**`:

* `/api/sedes` — Gestión de sedes deportivas
* `/api/pistas` — Gestión de pistas asociadas a cada sede
* `/api/disciplinas` — Catálogo de pruebas atléticas
* `/api/entrenadores` — Registro de entrenadores (validación de DNI único)
* `/api/atletas` — Registro de atletas y asignación de entrenador
* `/api/torneos` — Administración de torneos (validación de rango de fechas)
* `/api/inscripciones` — Inscripción de atletas por torneo y disciplina (control de duplicados y registro de marcas)
* `/api/reservas` — Reserva horaria de pistas con validación anti-solapamiento

---

## Interfaz Web / Frontend (Etapa 5)

Aplicación web responsiva servida desde `src/main/resources/static/` (`http://localhost:8080`) construida con **HTML5, CSS3, Bootstrap 5 y JavaScript (`fetch()`)**:

* **Dashboard en tiempo real:** Tarjetas de indicadores (KPIs) con el conteo actualizado de registros en las 8 entidades.
* **Gestión CRUD unificada:** Navegación por pestañas para administrar Sedes, Pistas, Disciplinas, Entrenadores, Atletas, Torneos, Inscripciones y Reservas de Pista mediante formularios modales dinámicos.
* **Validación y feedback visual:** Carga automática de listas desplegables relacionales y alertas claras ante reglas de negocio (DNI duplicado, fechas inválidas o solapamiento horario de pistas).