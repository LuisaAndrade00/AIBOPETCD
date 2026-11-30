
package com.mycompany.aibopetcd;

public class Veterinaria {
    public String nombre;
    public String direccion;
    public String telefono;
    public String horario;
    public String ubicacion;   
    public boolean disponible24h;

    public Veterinaria(String nombre, String direccion, String telefono,
                       String horario, String ubicacion, boolean disponible24h) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.horario = horario;
        this.ubicacion = ubicacion;
        this.disponible24h = disponible24h;
    }

    public void mostrar() {
        System.out.println("  " + nombre + " | " + direccion + " | Tel: " + telefono
                + " | Horario: " + horario);
        if (disponible24h) {
            System.out.println("  (Atiende las 24 horas)");
        }
    }
}
