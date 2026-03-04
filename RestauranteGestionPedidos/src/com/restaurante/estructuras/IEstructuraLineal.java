package com.restaurante.estructuras;

/*
 * Esta interfaz define los métodos básicos que debe implementar
 * cualquier estructura lineal genérica, como pilas o colas.
 * 
 * T representa el tipo de dato que almacenará la estructura.
 */
public interface IEstructuraLineal<T> {

    /*
     * Inserta un dato en la estructura.
     */
    void insertar(T dato);

    /*
     * Elimina y retorna un dato de la estructura.
     * Lanza una excepción si la estructura está vacía.
     */
    T eliminar();

    /*
     * Consulta el dato actual de la estructura sin eliminarlo.
     * Lanza una excepción si la estructura está vacía.
     */
    T consultar();

    /*
     * Verifica si la estructura está vacía.
     * Retorna true si no hay elementos.
     */
    boolean estaVacia();
}