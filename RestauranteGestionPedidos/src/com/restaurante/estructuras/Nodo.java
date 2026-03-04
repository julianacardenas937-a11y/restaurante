package com.restaurante.estructuras;

/*
 * Esta clase representa un nodo genérico para estructuras lineales enlazadas,
 * como pilas o colas. Cada nodo almacena un dato y un puntero al siguiente nodo.
 */
public class Nodo<T> {

    // ======================
    // ATRIBUTOS
    // ======================

    // Dato que guarda el nodo
    private T dato;

    // Referencia al siguiente nodo en la estructura
    private Nodo<T> siguiente;

    // ======================
    // CONSTRUCTOR
    // ======================

    /*
     * Constructor del nodo
     * Inicializa el dato recibido y pone el siguiente en null
     */
    public Nodo(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    // ======================
    // MÉTODOS GETTER
    // ======================

    /*
     * Devuelve el dato almacenado en el nodo
     */
    public T getDato() {
        return dato;
    }

    /*
     * Devuelve el siguiente nodo al que apunta este nodo
     */
    public Nodo<T> getSiguiente() {
        return siguiente;
    }

    // ======================
    // MÉTODO SETTER
    // ======================

    /*
     * Establece el nodo siguiente al que este nodo apunta
     */
    public void setSiguiente(Nodo<T> siguiente) {
        this.siguiente = siguiente;
    }
}