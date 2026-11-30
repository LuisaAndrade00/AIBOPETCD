
package com.mycompany.aibopetcd;

public class Vacuna {
    public String nombre;
    public String fechaAplicacion;
    public String proximaDosis;

    public Vacuna(String nombre, String fechaAplicacion, String proximaDosis) {
        this.nombre = nombre;
        this.fechaAplicacion = fechaAplicacion;
        this.proximaDosis = proximaDosis;
    }

    public void mostrar() {
        System.out.println("  Vacuna: " + nombre + " | Aplicada: " + fechaAplicacion
                + " | Proxima dosis: " + proximaDosis);
    }
}

