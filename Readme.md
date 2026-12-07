# SakilaORM — Gestor de Datos y ORM en Java (INF514)

Proyecto final de la asignatura **Programación II (INF514)**, en el cual se ponen en evidencia las habilidades adquiridas en el lenguaje de programación **Java** mediante el diseño e implementación de un **ORM (Object-Relational Mapping)** desde cero conectado a la base de datos **Sakila** en MySQL.

## Características Principales

* **Núcleo ORM Propio (`com.sakila.data`):** Conexión centralizada por JDBC (`DatabaseConnection`), interfaz genérica CRUD (`iDatapost<T>`) y clase padre abstracta híbrida (`DataContext<T>`) con operaciones transaccionales marcadas como `final`.
* **Modelo Orientado a Objetos (`com.sakila.models`):** Entidades concretas `final` para las tablas de Sakila aplicando composición/agregación para resolver llaves foráneas (`Country`, `City`, `Address`, `Language`, `Category`, `Actor`, `Film`, `FilmActor`, `FilmCategory`, `Store`, `Staff`, `Customer`, `Inventory`, `Rental`, `Payment`) y borrado lógico mediante estado `active`.
* **Arquitectura MVC (`com.sakila.controllers`):** Controladores genéricos y especializados con manejo sincronizado en memoria mediante `ArrayList` y `HashMap`.
* **Validaciones con Regex (`com.sakila.utils`):** Validación de formatos de fechas, teléfonos, correos electrónicos y documentos de identidad antes de persistir datos.
* **Reportes y Analítica (`com.sakila.reports`):** Exportación genérica a **CSV** y **JSON** utilizando comodines (`List<?>`), además de consultas estadísticas (totales, promedios y *aging* de cuentas por cobrar).
* **Interfaz de Consola (`com.sakila.ui`):** Menú interactivo para operar todo el flujo de negocio de renta de películas.

## Arquitectura y Diagrama UML

```mermaid
classDiagram
    class iDatapost~T~ {
        <<interface>>
        +post() boolean
        +get() List~T~
        +get(int id) T
        +get(String filter) List~T~
        +put() boolean
        +delete() boolean
    }

    class DatabaseConnection {
        -URL : String$
        -USER : String$-PASSWORD : String$
        -connection : Connection$+getConnection() Connection$
    }

    class DataContext~T~ {
        <<abstract>>
        #lastUpdate : Timestamp
        #active : boolean
        +post() boolean
        +get() List~T~
        +get(int id) T
        +get(String filter) List~T~
        +put() boolean
        +delete() boolean
        #getTableName()* String
        #mapRow(ResultSet)* T
    }

    class Country {
        <<final>>
        -countryId : int
        -country : String
    }

    class City {
        <<final>>
        -cityId : int
        -city : String
        -objPais : Country
    }

    class Address {
        <<final>>
        -addressId : int
        -address : String
        -objCity : City
    }

    class Language {
        <<final>>
        -languageId : int
        -name : String
    }

    class Category {
        <<final>>
        -categoryId : int
        -name : String
    }

    class Actor {
        <<final>>
        -actorId : int
        -firstName : String
        -lastName : String
    }

    class Film {
        <<final>>
        -filmId : int
        -title : String
        -objLanguage : Language
        -objOriginalLanguage : Language
    }

    class FilmActor {
        <<final>>
        -objActor : Actor
        -objFilm : Film
    }

    class FilmCategory {
        <<final>>
        -objFilm : Film
        -objCategory : Category
    }

    class Store {
        <<final>>
        -storeId : int
        -objManagerStaff : Staff
        -objAddress : Address
    }

    class Staff {
        <<final>>
        -staffId : int
        -firstName : String
        -objAddress : Address
        -objStore : Store
    }

    class Customer {
        <<final>>
        -customerId : int
        -firstName : String
        -objStore : Store
        -objAddress : Address
    }

    class Inventory {
        <<final>>
        -inventoryId : int
        -objFilm : Film
        -objStore : Store
    }

    class Rental {
        <<final>>
        -rentalId : int
        -objInventory : Inventory
        -objCustomer : Customer
        -objStaff : Staff
    }

    class Payment {
        <<final>>
        -paymentId : int
        -objCustomer : Customer
        -objStaff : Staff
        -objRental : Rental
        -amount : double
    }

    class EntityController~T~ {
        #prototype : T
        #items : List~T~
        #itemMap : Map~Integer, T~
        +loadAll() List~T~
        +create(T) boolean
        +findById(int) T
        +search(String) List~T~
        +update(T) boolean
        +delete(T) boolean
    }

    class ReportExporter {
        +exportToJson(List~?~, String) boolean$+exportToCsv(List~?~, String) boolean$
    }

    class StatisticsService {
        +printInventoryStats() void
        +printActorFilmStats() void
        +printRentalStatsBy(String) void
        +printPaymentStatsBy(String) void
        +printAccountsReceivableAging() void
    }

    iDatapost <|.. DataContext
    DataContext ..> DatabaseConnection : uses
    DataContext <|-- Country
    DataContext <|-- City
    DataContext <|-- Address
    DataContext <|-- Language
    DataContext <|-- Category
    DataContext <|-- Actor
    DataContext <|-- Film
    DataContext <|-- FilmActor
    DataContext <|-- FilmCategory
    DataContext <|-- Store
    DataContext <|-- Staff
    DataContext <|-- Customer
    DataContext <|-- Inventory
    DataContext <|-- Rental
    DataContext <|-- Payment

    City o-- Country
    Address o-- City
    Film o-- Language
    FilmActor o-- Actor
    FilmActor o-- Film
    FilmCategory o-- Film
    FilmCategory o-- Category
    Store o-- Address
    Staff o-- Address
    Customer o-- Store
    Customer o-- Address
    Inventory o-- Film
    Inventory o-- Store
    Rental o-- Inventory
    Rental o-- Customer
    Rental o-- Staff
    Payment o-- Customer
    Payment o-- Staff
    Payment o-- Rental