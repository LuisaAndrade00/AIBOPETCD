
package com.mycompany.aibopetcd;

public class Recordatorio {
    public int idRecordatorio;
    public String tipo;
    public String fecha;
    public String hora;
    public int idMascota;

    public Recordatorio(int idRecordatorio, int idMascota, String tipo, String fecha, String hora) {
        this.idRecordatorio = idRecordatorio;
        this.idMascota = idMascota;
        this.tipo = tipo;
        this.fecha = fecha;
        this.hora = hora;
    }

    public void mostrar() {
        System.out.println("  >> RECORDATORIO de " + tipo + ": " + fecha + " a las " + hora
                + " (mascota " + idMascota + ")");
    }
}
