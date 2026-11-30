
package com.mycompany.aibopetcd;

public class Usuario {
    public int idUsuario;
    public String nombre;
    public String correo;
    public String contrasena;
    public String telefono;
    public String ubicacion;

   
    public Usuario(int idUsuario, String nombre, String correo, String contrasena,
                   String telefono, String ubicacion) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.correo = correo;
        this.contrasena = contrasena;
        this.telefono = telefono;
        this.ubicacion = ubicacion;
    }

   
    public boolean iniciarSesion(String correo, String contrasena) {
        return this.correo.equals(correo) && this.contrasena.equals(contrasena);
    }
     public void mostrar() {
        System.out.println(nombre + " | " + correo + " | " + telefono + " | " + ubicacion);
    }
}
