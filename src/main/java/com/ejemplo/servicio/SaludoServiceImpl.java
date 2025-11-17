package com.ejemplo.servicio;

public class SaludoServiceImpl implements SaludoService {

    @Override
    public String saludar(String nombre) {
        return "Hola " + nombre + ", desde OSGi!";
    }
}
