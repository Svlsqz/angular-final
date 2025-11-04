package com.sistema.academico.excepcion;

public class RecursoDuplicadoExcepcion extends RuntimeException {
    public RecursoDuplicadoExcepcion(String mensaje) {
        super(mensaje);
    }
}