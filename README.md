# Fundamentos y Prácticas de Kotlin


## 🚀 Objetivos del Proyecto
Este proyecto tiene como objetivo servir de laboratorio personal para practicar, documentar y asentar 
las bases de las características fundamentales de **Kotlin**, aplicando principios de **Arquitectura Limpia** y 
una **estrategia de testing robusta**.


## 🛠️ Tecnologías propuestas
- **Lenguaje:** [Kotlin](https://kotlinlang.org/)
- **JDK:** 21
- **Sistema de Construcción:** Gradle (Kotlin DSL)
- **Gestión de Dependencias:** Version Catalog (`libs.versions.toml`)
- **Inyección de Dependencias:** [Koin](https://insert-koin.io/)
- **Testing:** JUnit 5, MockK

## 📂 Estructura del Proyecto
El proyecto sigue una estructura de Arquitectura Limpia, organizada en capas:
- `src/main/kotlin/domain`: Contiene los modelos, interfaces de repositorio y casos de uso (lógica de negocio pura).
- `src/main/kotlin/data`: Contiene las implementaciones de repositorio y el gestor de base de datos (detalles de persistencia).
- `src/main/kotlin/presentation`: Contiene el punto de entrada de la aplicación y la documentación.
- `src/main/resources/documentation`: Contiene la documentacion de las diversas areas del proyecto.
- `gradle/libs.versions.toml`: Centralización de versiones y librerías.

---
Creado para practicar y mejorar el dominio del ecosistema Kotlin.