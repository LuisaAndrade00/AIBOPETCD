
package com.mycompany.aibopetcd;
public class ReporteMascotaPerdida {
    public int idReporte;
    public int idMascota;
    public String descripcion;
    public String ubicacionExtravio;
    public String estado;   // activa o encontrada

    public ReporteMascotaPerdida(int idReporte, int idMascota, String descripcion,
                                 String ubicacionExtravio) {
        this.idReporte = idReporte;
        this.idMascota = idMascota;
        this.descripcion = descripcion;
        this.ubicacionExtravio = ubicacionExtravio;
        this.estado = "activa";
    }

    
    public void enviarAlerta() {
        System.out.println(">> ALERTA enviada a usuarios cerca de " + ubicacionExtravio
                + ": " + descripcion);
    }

    public void mostrar() {
        System.out.println("[" + idReporte + "] Mascota " + idMascota + " | " + descripcion
                + " | Visto por ultima vez en " + ubicacionExtravio + " | " + estado);
    }
}


