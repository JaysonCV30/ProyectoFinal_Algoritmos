package org.OptimizadorLogistics;

public class NodoAVL<T> {
    T dato;
    int altura;
    NodoAVL<T> izquierdo;
    NodoAVL<T> derecho;

    public NodoAVL(T dato) {
        this.dato = dato;
        this.altura = 1;
    }
}