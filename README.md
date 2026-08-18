# SpeedFast

# 🧠 Evaluación Desarrollo Orientado a Objetos 2 – Semana 1

## 👤 Autor del proyecto

* **Nombre completo:** Yessica Ximena Brevis Garnica
* **Sección:** 002A
* **Carrera:** Analista Programador Computacional
* **Sede:** Online

---

# 📘 Descripción general del sistema

Este proyecto corresponde a la Evaluación de la **Semana 1** de la asignatura **Desarrollo Orientado a Objetos 2**.

El sistema fue desarrollado en **Java** utilizando **IntelliJ IDEA**, con el objetivo de representar el funcionamiento de una empresa de reparto llamada **SpeedFast**.

El sistema permite gestionar tres tipos de pedidos:

* **Pedido de Comida**
* **Pedido de Encomienda**
* **Pedido Express**

Cada tipo de pedido posee diferentes reglas para la asignación de un repartidor.

En este proyecto se aplican conceptos fundamentales de la **Programación Orientada a Objetos 2**, especialmente:

* Herencia.
* Polimorfismo.
* Sobrescritura de métodos (`@Override`).
* Sobrecarga de métodos.
* Clases y objetos.
* Constructores.
* Encapsulamiento mediante atributos privados.
* Uso de métodos `getter`.
* Arreglos de objetos.

---

# 🧱 Estructura general del proyecto

```plaintext
📁 src/

├── Main.java
│   # Clase principal encargada de ejecutar y probar el sistema.
│
├── Pedido.java
│   # Clase base que representa un pedido genérico.
│
├── PedidoComida.java
│   # Representa los pedidos de comida.
│   # Sobrescribe asignarRepartidor().
│
├── PedidoEncomienda.java
│   # Representa los pedidos de encomienda.
│   # Sobrescribe asignarRepartidor().
│
└── PedidoExpress.java
    # Representa los pedidos Express.
    # Sobrescribe asignarRepartidor().
```

---

# 📦 Clase Pedido

La clase `Pedido` corresponde a la clase base del sistema.

Contiene los siguientes atributos:

* `idPedido`: Identificador del pedido.
* `direccionEntrega`: Dirección donde se debe entregar el pedido.
* `tipoPedido`: Tipo de pedido.

Además, define el método:

```java
asignarRepartidor()
```

Este método entrega un comportamiento genérico que posteriormente es personalizado por las clases hijas.

También contiene una versión sobrecargada del método:

```java
asignarRepartidor(String nombreRepartidor)
```

Esta versión permite asignar el pedido indicando directamente el nombre del repartidor.

---

# 🍔 PedidoComida

La clase `PedidoComida` hereda de `Pedido`.

Para este tipo de pedido se debe verificar que el repartidor cuente con una **mochila térmica**, debido a que se transportan alimentos.

El método `asignarRepartidor()` es sobrescrito mediante `@Override` para implementar esta lógica específica.

También se implementa la versión sobrecargada:

```java
asignarRepartidor(String nombreRepartidor)
```

Esta permite asignar el pedido a un repartidor determinado y realizar la validación correspondiente.

---

# 📦 PedidoEncomienda

La clase `PedidoEncomienda` hereda de `Pedido`.

Para este tipo de servicio se deben realizar validaciones relacionadas con:

* Peso de la encomienda.
* Estado del embalaje.

Al igual que las demás subclases, sobrescribe el método:

```java
asignarRepartidor()
```

Además, implementa la versión sobrecargada:

```java
asignarRepartidor(String nombreRepartidor)
```

permitiendo asignar el pedido a un repartidor específico.

---

# 🛒 PedidoExpress

La clase `PedidoExpress` hereda de `Pedido`.

Este tipo de pedido corresponde a compras de supermercado o farmacia.

Su regla de asignación consiste en buscar un repartidor que se encuentre:

* Más cercano al lugar de entrega.
* Con disponibilidad inmediata.

La clase sobrescribe el método:

```java
asignarRepartidor()
```

y también implementa la versión sobrecargada:

```java
asignarRepartidor(String nombreRepartidor)
```

---

# 🔄 Polimorfismo y sobrescritura

El proyecto utiliza **polimorfismo** mediante la sobrescritura del método `asignarRepartidor()`.

Las clases:

```java
PedidoComida
PedidoEncomienda
PedidoExpress
```

heredan de:

```java
Pedido
```

pero cada una proporciona su propio comportamiento para el método `asignarRepartidor()`.

De esta manera, un objeto puede ser tratado como un `Pedido`, pero ejecutar el comportamiento específico de su clase correspondiente.

Ejemplo:

```java
Pedido[] pedidos = {
    pedidoComida,
    pedidoEncomienda,
    pedidoExpress
};

for (Pedido pedido : pedidos) {
    pedido.asignarRepartidor();
}
```

---

# 🔀 Sobrecarga de métodos

El proyecto también implementa **sobrecarga** del método `asignarRepartidor()`.

Se utilizan dos versiones:

```java
asignarRepartidor()
```

y:

```java
asignarRepartidor(String nombreRepartidor)
```

La diferencia entre ambos métodos es la cantidad y tipo de parámetros que reciben.

Esto permite asignar un repartidor de forma general o indicando directamente el nombre del repartidor.

---

# ✅ Funcionalidades desarrolladas

* Creación de una clase base `Pedido`.
* Creación de tres clases especializadas.
* Aplicación de herencia mediante `extends`.
* Implementación de sobrescritura mediante `@Override`.
* Implementación de sobrecarga de métodos.
* Aplicación de polimorfismo.
* Creación de objetos de cada tipo de pedido.
* Asignación de repartidores según el tipo de servicio.
* Validación de mochila térmica para pedidos de comida.
* Validación de peso y embalaje para encomiendas.
* Validación de cercanía y disponibilidad para pedidos Express.
* Pruebas de funcionamiento mediante la clase `Main`.
* Impresión de resultados y mensajes en consola.

---


# ⚙️ Tecnologías utilizadas

* **Lenguaje:** Java
* **IDE:** IntelliJ IDEA
* **Paradigma:** Programación Orientada a Objetos
* **Control de versiones:** Git / GitHub

---

# ▶️ Instrucciones para ejecutar el proyecto

1. Clonar o descargar el repositorio desde GitHub.

2. Abrir **IntelliJ IDEA**.

3. Seleccionar **Open** y abrir la carpeta del proyecto `SpeedFast`.

4. Ubicar la carpeta `src`.

5. Abrir la clase:

```plaintext
Main.java
```

6. Ejecutar el método `main()` utilizando el botón **Run ▶** de IntelliJ IDEA.

7. Revisar los resultados en la consola.

---

# 🎯 Objetivo de aprendizaje

El objetivo principal de este proyecto es demostrar la aplicación práctica de conceptos de **Programación Orientada a Objetos**, utilizando herencia, polimorfismo, sobrescritura y sobrecarga de métodos para resolver diferentes necesidades dentro de un sistema de reparto.

El proyecto permite comprender cómo una clase base puede definir comportamientos generales y cómo las clases especializadas pueden modificar dichos comportamientos de acuerdo con sus propias reglas de negocio.
