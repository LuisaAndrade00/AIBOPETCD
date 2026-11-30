package com.mycompany.aibopetcd;

import java.util.ArrayList;

public class HistorialMedico {

    public String alergias;
    public String enfermedades;
    public String observaciones;

    public ArrayList<Vacuna> vacunas;
    public ArrayList<Medicamento> medicamentos;

    // esto es un comentario para probar lo de las ramas

    public HistorialMedico(String alergias) {

        this.alergias = alergias;
        this.enfermedades = "Ninguna";
        this.observaciones = "Ninguna";

        this.vacunas = new ArrayList<>();
        this.medicamentos = new ArrayList<>();
    }

   
    public void agregarConsulta(String observaciones) {

        this.observaciones = observaciones;
    }

    

    public void registrarVacuna(Vacuna v) {

        vacunas.add(v);
    }


    public void registrarMedicamento(Medicamento m) {

        medicamentos.add(m);
    }

    
    public void mostrar() {

        System.out.println("\n===== HISTORIAL MEDICO =====");

        System.out.println("Alergias: " + alergias);
        System.out.println("Enfermedades: " + enfermedades);
        System.out.println("Observaciones: " + observaciones);

        System.out.println("\n VACUNAS");

        if (vacunas.isEmpty()) {

            System.out.println("Sin vacunas registradas.");

        } else {

            for (Vacuna v : vacunas) {
                v.mostrar();
            }
        }

        System.out.println("\nMEDICAMENTOS");

        if (medicamentos.isEmpty()) {

            System.out.println("Sin medicamentos registrados.");

        } else {

            for (Medicamento m : medicamentos) {
                m.mostrar();
            }
        }
    }
}