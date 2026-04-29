
# 📚 Sistema de Gestión de Biblioteca Municipal
### Proyecto de Consolidación Java - Curso Adams IFCD0052PO 2026

## 🎯 Objetivo
Crear una aplicación de consola diseñada para la gestión de inventario bibliográfico. El sistema permite clasificar automáticamente diferentes tipos de publicaciones (Libros y Revistas), gestionar préstamos mediante interfaces y realizar búsquedas optimizadas mediante estructuras de datos avanzadas.

Los alumnos disponen de 5 días para realizar la práctica.

## 🚀 Funcionalidades
- **Carga de Datos Dinámica:** Procesamiento de cadenas de texto mediante `StringTokenizer` para la simulación de carga desde base de datos o CSV.
- **Clasificación Inteligente:** Identificación automática entre `Libro` y `Revista` basada en metadatos (presencia de ediciones).
- **Buscador de Alto Rendimiento:** Implementación de `HashMap` para localizar artículos por ISBN con complejidad constante $O(1)$.
- **Sistema de Préstamos:** Lógica de negocio protegida; solo los elementos que implementan la interfaz `Prestable` pueden ser retirados.
- **Gestión de Errores:** Control de flujo mediante bloques `try-catch` para evitar cierres inesperados por entradas de usuario inválidas (`InputMismatchException`).

## 🏗️ Arquitectura del Proyecto
Basado en los principios de la Programación Orientada a Objetos (POO):
- `Ficha`: Clase abstracta que define el estado base del inventario.
- `Libro` & `Revista`: Clases especializadas con comportamientos específicos.
- `Prestable`: Interfaz que define el contrato para artículos susceptibles de préstamo.
- `MainBiblioteca`: Motor del programa con menú interactivo y lógica de búsqueda.

## 🛠️ Tecnologías utilizadas
- **IDE:** Eclipse 2025.12
- **Lenguaje:** Java SE (Colecciones, Polimorfismo, Interfaces)
- **Control de Versiones:** Git & GitHub

## 👤 Autor
Javier Díaz- Docente de Programación Java en Adams.