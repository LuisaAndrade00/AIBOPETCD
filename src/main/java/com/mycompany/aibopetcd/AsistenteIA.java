
package com.mycompany.aibopetcd;
public class AsistenteIA {

    
    public String interpretarComando(String comando) {
        String texto = comando.toLowerCase();
        if (texto.contains("veterinaria")) {
            return "busqueda";
        } else if (texto.contains("recordatorio")) {
            return "recordatorio";
        } else if (texto.contains("perdi") || texto.contains("extravi")) {
            return "reporte";
        } else if (texto.contains("historial")) {
            return "historial";
        } else {
            return "consulta";
        }
    }


    public String generarRespuesta(String tipo) {
        if (tipo.equals("busqueda")) {
            return "Buscando veterinarias cercanas...";
        } else if (tipo.equals("recordatorio")) {
            return "Estos son tus recordatorios:";
        } else if (tipo.equals("reporte")) {
            return "Puedes reportar tu mascota perdida con la opcion 8 del menu.";
        } else if (tipo.equals("historial")) {
            return "Este es el historial medico:";
        } else {
            return "Consejo: manten al dia las vacunas y las revisiones con el veterinario.";
        }
    }
}
