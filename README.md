# 🏫 Proyecto Colegio - Java + MySQL y Versión PHP

Este proyecto fue desarrollado como parte de una entrega académica en donde se busca construir un sistema de gestión escolar completo.  
El objetivo es demostrar el uso de **Java* conectado a una base de datos MySQL (phpMyAdmin), y en paralelo una versión desarrollada en **PHP + HTML + Bootstrap** para comparación y práctica.  

---

## ✨ Funcionalidades principales

El sistema gestiona las siguientes entidades:
- 👨‍🎓 **Estudiantes** → se registran y se pueden relacionar con materias, notas y horarios.  
- 👩‍🏫 **Maestros** → con sus propios horarios asignados.  
- 📚 **Materias** → asignadas tanto a estudiantes como a maestros.  
- 📝 **Notas** → asociadas a estudiantes y materias.  
- ⏰ **Horarios** → permiten ver qué materias cursa cada estudiante y qué horarios atiende cada maestro.  

### Servicios implementados
1. **Insertar información** (`INSERT`):
   - Registrar estudiantes, maestros, materias, notas y horarios.
2. **Consultar información** (`SELECT`):
   - Listado de todas las entidades.
3. **Consultas Relacionales con INNER JOIN**:
   - Ejemplo: *mostrar qué materias cursa un estudiante, junto con su nota y horario*.  
   - Ejemplo: *mostrar qué materias imparte un maestro y en qué horario*.  

---

## ⚙️ Requisitos previos

Para la **versión Java (Spring Boot):**
- [Java JDK 17+](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)  
- [Apache Maven](https://maven.apache.org/download.cgi)  
- [XAMPP / MySQL / phpMyAdmin](https://www.apachefriends.org/es/index.html)  

Para la **versión PHP:**
- [XAMPP (Apache + MySQL)](https://www.apachefriends.org/es/index.html)  
- Navegador web moderno (Chrome, Edge, Firefox).  

---



---

## 🛢️ Base de Datos: `colegio`

El proyecto usa una base de datos MySQL llamada **`colegio`**.  

### Tablas principales
- `estudiantes`
- `maestros`
- `materias`
- `notas`
- `horarios`

### Relaciones
- Cada **estudiante** tiene **muchas notas** y **muchos horarios**.  
- Cada **maestro** puede dictar **varias materias** y tener **varios horarios**.  
- Las **materias** se relacionan tanto con **estudiantes** como con **maestros**.  

Ejemplo de INNER JOIN usado:  
```sql
SELECT e.nombre AS estudiante, m.nombre AS materia, n.valor AS nota, h.dia, h.hora_inicio, h.hora_fin
FROM estudiantes e
INNER JOIN notas n ON e.id = n.id_estudiante
INNER JOIN materias m ON n.id_materia = m.id
INNER JOIN horarios h ON e.id = h.id_estudiante;



