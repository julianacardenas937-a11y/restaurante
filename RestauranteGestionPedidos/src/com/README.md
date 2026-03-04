#  Sistema de Gestión de Pedidos de Restaurante

mi taller final implementa un **sistema de pedidos para un restaurante**, donde se pueden registrar, atender y consultar pedidos de manera organizada. Se utiliza **Java** con estructuras de datos personalizadas: pilas, colas y listas enlazadas.


##  Funcionalidades principales

* Registrar pedidos con nombre de cliente, descripción y tipo (`URGENTE` o `LLEVAR`).
* Atender pedidos, priorizando los urgentes.
* Consultar el siguiente pedido sin atenderlo.
* Mostrar todos los pedidos pendientes.
* Buscar un pedido por su número.
* Mostrar historial completo de pedidos.
* Mostrar estadísticas: total de pedidos, pendientes urgentes, pendientes para llevar y completados.



##  Estructura del proyecto

* **modelo**

  * `Pedido.java`: representa un pedido con número único, cliente, descripción, tipo, fecha y estado.
* **estructuras**

  * `Nodo.java`: nodo genérico para listas enlazadas.
  * `Pila.java`: pila genérica (LIFO) para pedidos urgentes.
  * `Cola.java`: cola genérica (FIFO) para pedidos para llevar.
  * `ListaEnlazada.java`: lista enlazada genérica para historial de pedidos.
  * `IEstructuraLineal.java`: interfaz que define operaciones básicas de estructuras lineales.
* **sistema**

  * `SistemaRestaurante.java`: lógica principal del sistema, organiza las estructuras y gestiona los pedidos.
  * `Main.java`: interfaz de consola para interactuar con el usuario.

---

## ⚙ Cómo usarlo

1. Ejecutar la clase `Main.java`.

2. Interactuar con el menú en consola:

* Registrar pedido
* Atender siguiente pedido
* Ver siguiente pedido
* Mostrar pendientes
* Buscar pedido
* Ver historial
* Ver estadísticas


## Cómo funciona

* Los pedidos urgentes se almacenan en una **pila** (último en entrar, primero en salir).
* Los pedidos para llevar se almacenan en una **cola** (primero en entrar, primero en salir).
* Todos los pedidos se registran en una **lista enlazada** para mantener el historial completo.
* El sistema permite consultar, atender y generar estadísticas de manera organizada y eficiente.

