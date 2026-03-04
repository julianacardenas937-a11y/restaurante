package com.restaurante.modelo;

// Importo estas clases porque necesito trabajar con fecha y hora
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/*
 * Esta clase representa un pedido dentro del sistema del restaurante.
 * Aquí guardo toda la información relevante de cada pedido.
 */
public class Pedido {

    // Variable estática para generar números consecutivos automáticamente.
    // Es estática porque quiero que todos los pedidos compartan el mismo contador.
    private static int contadorPedidos = 1;

    // Atributos del pedido
    private int numeroPedido;          // Número único del pedido
    private String nombreCliente;      // Nombre del cliente
    private String descripcion;        // Descripción del pedido
    private String tipoPedido;         // Tipo: URGENTE o LLEVAR
    private LocalDateTime horaRegistro;// Fecha y hora del registro
    private String estado;             // Estado del pedido

    /*
     * Constructor de la clase.
     * Este método se ejecuta cada vez que se crea un nuevo pedido.
     */
    public Pedido(String nombreCliente, String descripcion, String tipoPedido) {

        // Asigno el número actual del contador y luego lo incremento
        this.numeroPedido = contadorPedidos++;

        // Guardo el nombre del cliente recibido como parámetro
        this.nombreCliente = nombreCliente;

        // Guardo la descripción del pedido
        this.descripcion = descripcion;

        // Convierto el tipo a mayúsculas para evitar errores
        this.tipoPedido = tipoPedido.toUpperCase();

        // Registro automáticamente la fecha y hora actual del sistema
        this.horaRegistro = LocalDateTime.now();

        // Todo pedido nuevo inicia en estado PENDIENTE
        this.estado = "PENDIENTE";
    }

    // ======================
    // MÉTODOS GETTERS
    // ======================

    // Devuelve el número del pedido
    public int getNumeroPedido() {
        return numeroPedido;
    }

    // Devuelve el nombre del cliente
    public String getNombreCliente() {
        return nombreCliente;
    }

    // Devuelve la descripción del pedido
    public String getDescripcion() {
        return descripcion;
    }

    // Devuelve el tipo del pedido
    public String getTipoPedido() {
        return tipoPedido;
    }

    // Devuelve la fecha y hora del registro
    public LocalDateTime getHoraRegistro() {
        return horaRegistro;
    }

    // Devuelve el estado actual del pedido
    public String getEstado() {
        return estado;
    }

    // ======================
    // SETTER
    // ======================

    // Este método permite cambiar el estado del pedido
    // Lo uso cuando el pedido es atendido
    public void setEstado(String estado) {
        this.estado = estado;
    }

    // ======================
    // MÉTODO toString
    // ======================

    /*
     * Este método lo sobrescribo para que cuando imprima el objeto,
     * la información aparezca organizada y fácil de leer.
     */
    @Override
    public String toString() {

        // Defino el formato en que quiero mostrar la fecha
        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        // Retorno la información formateada del pedido
        return String.format(
                "[Pedido #%d] Cliente: %s | Tipo: %s | Estado: %s\n" +
                "Descripción: %s\nHora: %s",
                numeroPedido,
                nombreCliente,
                tipoPedido,
                estado,
                descripcion,
                horaRegistro.format(formato)
        );
    }
}