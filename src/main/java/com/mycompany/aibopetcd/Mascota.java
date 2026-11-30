
package com.mycompany.aibopetcd;

public class Mascota {

    public int idMascota;
    public String nombre;
    public String especie;
    public String raza;
    public String edad;
    public String sexo;
    public float peso;
    public String alergias;
    public String estado;
    public int idUsuario;

    public HistorialMedico historial;

    
    public Mascota(int idMascota, String nombre, String especie,
            String raza, String edad, String sexo, float peso,
            String alergias, int idUsuario) {

        this.idMascota = idMascota;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.sexo = sexo;
        this.peso = peso;
        this.alergias = alergias;
        this.idUsuario = idUsuario;

        this.estado = "activa";

       
        this.historial = new HistorialMedico(alergias);
    }

   

    public void mostrar() {

        System.out.println("\n===== INFORMACION DE LA MASCOTA =====");

        System.out.println("ID de mascota: " + idMascota);
        System.out.println("Nombre: " + nombre);
        System.out.println("Especie: " + especie);
        System.out.println("Raza: " + raza);
        System.out.println("Edad: " + edad + " anios");
        System.out.println("Sexo: " + sexo);
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Alergias: " + alergias);
        System.out.println("Estado: " + estado);
    }
}