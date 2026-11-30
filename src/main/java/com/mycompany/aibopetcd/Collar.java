
package com.mycompany.aibopetcd;
//BACKLOG ( TODAVIA ESTA FUNCIÓN NO ESTA LISTA)


public class Collar {

    public int idCollar;
    public int idMascota;
    public String nombreMascota;
    public String tipo;
    public String codigoQR;
    public boolean estado;
    public boolean gpsActivo;
    public double latitud;
    public double longitud;
    public int bateria;
    public String ubicacionCompartida;

    

    public Collar(int idCollar, String tipo, String codigoQR) {

        this.idCollar = idCollar;
        this.tipo = tipo;
        this.codigoQR = codigoQR;

        this.estado = true;
        this.gpsActivo = false;
        this.bateria = 100;
        this.idMascota = 0;

        this.nombreMascota = "";
        this.ubicacionCompartida = "Sin ubicacion registrada";
    }

    

    public void asignarNombreMascota(String nombre) {
        this.nombreMascota = nombre;
    }

    

    public boolean vincularCollar(int idMascota) {

        if (this.idMascota != 0) {
            return false;
        }

        this.idMascota = idMascota;

        return true;
    }

    

    public boolean desvincularCollar(int idCollar) {

        if (this.idCollar == idCollar && this.idMascota != 0) {

            this.idMascota = 0;
            this.nombreMascota = "";

            return true;
        }

        return false;
    }

    

    public String consultarPerfilQR(String codigoQR) {

        if (this.codigoQR.equals(codigoQR) && idMascota != 0) {

            return "Collar " + idCollar
                    + " pertenece a la mascota "
                    + nombreMascota;
        }

        return "Codigo QR no valido.";
    }

    
    public String consultarUbicacion(int idCollar) {

        if (this.idCollar == idCollar) {

            if (!ubicacionCompartida.equals("Sin ubicacion registrada")) {
                return "Mascota: " + nombreMascota
                        + " | Ubicacion: " + ubicacionCompartida;
            }

            if (tipo.equals("GPS")) {

                return "Latitud: " + latitud
                        + " | Longitud: " + longitud;
            }

            return "No hay ubicacion registrada.";
        }

        return "Collar no encontrado.";
    }

    

    public boolean actualizarUbicacion(double latitud, double longitud) {

        if (tipo.equals("GPS") && gpsActivo) {

            this.latitud = latitud;
            this.longitud = longitud;

            return true;
        }

        return false;
    }

    // COMPARTIR UBICACION MEDIANTE DESCRIPCION

    public boolean compartirUbicacion(int idMascota, String ubicacion) {

        if (this.idMascota == idMascota && estado) {

            this.ubicacionCompartida = ubicacion;

            notificarDueno(
                    idMascota,
                    "Tu mascota " + nombreMascota
                    + " fue encontrada en: " + ubicacion
            );

            return true;
        }

        return false;
    }

    
    public boolean notificarDueno(int idMascota, String mensaje) {

        if (this.idMascota == idMascota) {

            System.out.println("\n===== NOTIFICACION =====");
            System.out.println(mensaje);

            return true;
        }

        return false;
    }

    

    public boolean activarGPS(int idCollar) {

        if (this.idCollar == idCollar && tipo.equals("GPS")) {

            gpsActivo = true;

            return true;
        }

        return false;
    }

    

    public boolean desactivarGPS(int idCollar) {

        if (this.idCollar == idCollar && tipo.equals("GPS")) {

            gpsActivo = false;

            return true;
        }

        return false;
    }

    

    public int consultarBateria(int idCollar) {

        if (this.idCollar == idCollar) {
            return bateria;
        }

        return 0;
    }

    

    public boolean validarMembresia(int idMascota) {

        return estado && this.idMascota == idMascota;
    }

    

    public boolean consultarEstado(int idCollar) {

        return this.idCollar == idCollar && estado;
    }

    

    public void mostrar() {

        System.out.println("\n INFORMACION DEL COLLAR");

        System.out.println("ID del collar: " + idCollar);
        System.out.println("Tipo: " + tipo);
        System.out.println("Codigo QR: " + codigoQR);

        System.out.println(
                "Mascota: "
                + (idMascota == 0 ? "Ninguna" : nombreMascota)
        );

        System.out.println("ID de mascota: " + idMascota);
        System.out.println("Bateria: " + bateria + "%");

        System.out.println(
                "GPS: " + (gpsActivo ? "Activado" : "Desactivado")
        );

        System.out.println(
                "Estado: " + (estado ? "Activo" : "Inactivo")
        );
    }
}