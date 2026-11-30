
package com.mycompany.aibopetcd;

public class Medicamento {
    public String nombre;
    public String dosis;
    public String frecuencia;

    public Medicamento(String nombre, String dosis, String frecuencia) {
        this.nombre = nombre;
        this.dosis = dosis;
        this.frecuencia = frecuencia;
    }

    public void mostrar() {
        System.out.println("  Medicamento: " + nombre + " | Dosis: " + dosis
                + " | Frecuencia: " + frecuencia);
    }
}

