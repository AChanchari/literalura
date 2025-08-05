package com.stackjab.libros.repository;

public interface IConvierteDatos {
    <T> T obenerDatos(String json, Class<T> clase);
}
