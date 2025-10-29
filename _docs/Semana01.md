

# Semana 01 - Introducción al Paradigma Orientado a Objetos

**Tipo de Negocio:** Galería de Arte Contemporáneo  
**Nombre Comercial:** Arte y Color  
**Ubicación:** Bogotá, Zona G  
**Especialidad:** Exposición y venta de obras de arte, pinturas, esculturas y fotografías

---
### Descripción Breve
Arte y Color es una galería de arte que exhibe y comercializa obras de artistas nacionales e internacionales. Organiza exposiciones mensuales, cuenta con 8 curadores de arte y gestiona un catálogo de más de 300 obras.

---
### Actividad 1: Identificación de Objetos (Ejercicio 01)

**Instrucciones:**
- Lee el material teórico de la semana sobre conceptos fundamentales de POO
- Identifica **5 objetos principales** que existen en una galería de arte
- Para cada objeto, describe:
  - ¿Qué es? (definición)
  - ¿Qué características tiene? (atributos)
  - ¿Qué puede hacer? (comportamientos/métodos)


## Solución


Objeto: **Fotografia**
- **OBJETO**:Imagen capturada por un fotógrafo profesional con valor artístico y emocional.
- **CARACTERISTICAS**:Titulo.artista,tecnica,año de creacion,precio,dimensiones.
- **COMPORTAMIENTOS**:Exhibir fotografía,registrar venta o préstamo,calcular comisión.

---
Objeto: **Escultura**
- **OBJETO**:Obra tridimensional creada con materiales como piedra, bronce o metal, exhibida como pieza en una galería.
- **CARACTERISTICAS**:Titulo,artista,material,año,peso.
- **COMPORTAMIENTOS**:Exhibir escultura,controlar condiciones ambientales,verificar estado de conservación,registrar préstamo o traslado.

---
Objeto:**Instalación** 
- **OBJETO**:Obra artística que transforma un espacio usando objetos, luces, sonidos u otros materiales.
- **CARACTERISTICAS**:Titulo,artista,tecnica,año de creacion,precio.
- **COMPORTAMIENTOS**:Montar y desmontar la instalación,controlar iluminación y ambiente,registrar mantenimiento,calcular costos de montaje.

---
Objeto:**Pintura**
- **OBJETO**:Una creación artística realizada con pintura sobre un soporte,que se exhibe o vende en la galería.
- **CARACTERISTICAS**:Titulo,artista,tecnica,año de creacion,precio,dimensiones.
- **COMPORTAMIENTOS**:Exhibir la pintura,calcular comisión por venta,registrar venta,Verificar autenticidad.

---
Objeto:**Arte en vivo**
- **OBJETO**:Expresión artística en la que el cuerpo del artista es el medio de la obra, presentada ante el público en un tiempo y espacio determinados.
- **CARACTERISTICAS**:Titulo,artista,tecnica,año de creación,precio,duracion.
- **COMPORTAMIENTOS**:Programar presentación,registrar asistencia,controlar tiempos y condiciones,evaluar impacto o reseñas.

---
### Actividad 2: Comparación de Paradigmas (Ejercicio 02)

**Instrucciones:**
- Investiga las diferencias entre programación estructurada y POO
- Escribe un ejemplo conceptual de cómo se manejaría la información de una obra de arte en:
  1. **Programación estructurada** (usando variables sueltas y funciones)
  2. **Programación orientada a objetos** (usando una clase)


## Solución

**PROGRAMACION ESTRUCTURADA**:

- Secuencias de instrucciones.
- Funciones/procedimientos.
- Variables globales.
- Estructuras de control.
- Enfoque: PROCEDIMIENTOS. 

**POO**:

- Se creo con el fin de resolver una crisis del software.
- En los proyectos grandes permite organizacion.
- No es perfecto para todo.
- Se adapta nuevas necesidades.
- Permite modelar objetos del mundo real en codigo.
- Sus pilares son:Encapsulación,Herencia,Polimorfismo,Abstracción.

1. **Programación estructurada** (usando variables sueltas y funciones)

  - Se crea una clase publica Informacion de Obra.
  - Se crea las variables de la obra (Titulo,artistas,tecnica,etc..) que pertenecen a la clase creada.
  - Crear una funcion para agregar los datos de las obras y mostrarlas.
  - Creo otra funcion  para que muestre si hay obras disponibles,cuales hay disponibles y si estan vendidas.
  - Se crea Condicionales para tomar las desiciones. 
  - Creo la funcion main para iniciar el progrma.

2. **Programación orientada a objetos** (usando una clase)

- Se crea una clase objeto obra.
- Se crea los atributos que seria los datos encapsulados en el objeto (nombre,tecnica,precio,etc.)
- Se crea un constructor para la gestion de los atributos.
- Se crea un metodo set y get para modificar los valores de los atributos.
- Se crea una funcion para mostrar la informacion de la obras.
- Se crea otra clase main donde se creen nuevos objetos tipo obra de la clase obra y que este main permita ejecutar las funciones y metodos del constructor y permita mostrar informacion y modificarla.

### Actividad 3: Primera Clase Simple (Ejercicio 03)

**Instrucciones:**
Crea tu primera clase en Java llamada `Artwork` (Obra de Arte) con:
- **3 atributos** (ej: `title`, `artist`, `price`)
- **1 constructor** que inicialice los atributos
- **1 método** que muestre la información de la obra

---
**Instrucciones adicionales:**
1. Crea una clase `Main` con el método `main`
2. Instancia **3 objetos diferentes** de tipo `Artwork`
3. Llama al método `showInfo()` para cada objeto

---

### Actividad 4: Múltiples Objetos (Ejercicio 04)

**Instrucciones:**
Amplía el ejercicio anterior:
- Crea al menos **5 objetos** de tipo `Artwork` con datos diferentes
- Cada obra debe tener información coherente con una galería de arte real
- Muestra la información de todas las obras

---