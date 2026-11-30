
package com.mycompany.aibopetcd;

import java.util.ArrayList;
import java.util.Scanner;

public class AIBOPETCD {

    static Scanner teclado = new Scanner(System.in);

    static ArrayList<Usuario> usuario = new ArrayList<>();
    static ArrayList<Mascota> mascota = new ArrayList<>();
    static ArrayList<Recordatorio> recordatorio = new ArrayList<>();
    static ArrayList<Veterinaria> veterinarias = new ArrayList<>();
    static ArrayList<ReporteMascotaPerdida> reporte = new ArrayList<>();
    static ArrayList<Collar> collares = new ArrayList<>();

    static Usuario usuarioActual = null;

    static int contadorUsuarios = 2;
    static int contadorMascotas = 102;
    static int contadorRecordatorios = 1;
    static int contadorReportes = 1;
    static int contadorCollares = 1;


    // este es un comentario en la rama feature examples
    public static void main(String[] args) {

        System.out.println("===== BIENVENIDO A AIBOPET =====");

        int opcion = -1;

        while (opcion != 0) {

            if (usuarioActual == null) {

                System.out.println("\n===== MENU PRINCIPAL =====");
                System.out.println("1. Registrarse");
                System.out.println("2. Iniciar sesion");
                System.out.println("0. Salir");

                opcion = leerNumero("Elige una opcion: ");

                if (opcion == 1) {
                    registrarUsuario();
                } else if (opcion == 2) {
                    iniciarSesion();
                } else if (opcion != 0) {
                    System.out.println("Opcion no valida.");
                }

            } else {

                System.out.println("\n===== MENU (" + usuarioActual.nombre + ") =====");
                System.out.println("1. Registrar mascota");
                System.out.println("2. Ver mis mascotas");
                System.out.println("3. Ver historial medico");
                System.out.println("4. Registrar vacuna");
                System.out.println("5. Registrar medicamento");
                System.out.println("6. Crear recordatorio");
                System.out.println("7. Ver recordatorios");
                System.out.println("8. Reportar mascota perdida");
                System.out.println("9. Buscar veterinarias cercanas");
                System.out.println("10. Asistente IA");
                System.out.println("11. Registrar tu collar");
                System.out.println("12. Usar collar inteligente");
                System.out.println("13. Cerrar sesion");
                System.out.println("0. Salir");

                opcion = leerNumero("Elige una opcion: ");

                if (opcion == 1) registrarMascota();
                else if (opcion == 2) verMascotas();
                else if (opcion == 3) verHistorial();
                else if (opcion == 4) registrarVacuna();
                else if (opcion == 5) registrarMedicamento();
                else if (opcion == 6) crearRecordatorio();
                else if (opcion == 7) verRecordatorios();
                else if (opcion == 8) reportarPerdida();
                else if (opcion == 9) buscarVeterinarias();
                else if (opcion == 10) usarAsistente();
                else if (opcion == 11) vincularCollar();
                else if (opcion == 12) usarCollar();
                else if (opcion == 13) {
                    usuarioActual = null;
                    System.out.println("Sesion cerrada correctamente.");
                } else if (opcion != 0) {
                    System.out.println("Opcion no valida.");
                }
            }
        }

        System.out.println("Gracias por usar AIBOPET. Hasta pronto!");
    }

    // Usuarios

    static void registrarUsuario() {

        String nombre = leerTexto("Nombre: ");
        String correo = leerTexto("Correo: ");
        String contrasena = leerTexto("Contrasena: ");
        String telefono = leerTexto("Telefono: ");
        String ubicacion = leerTexto("Ciudad donde vives: ");

        Usuario nuevo = new Usuario(
                contadorUsuarios,
                nombre,
                correo,
                contrasena,
                telefono,
                ubicacion
        );

        usuario.add(nuevo);
        contadorUsuarios++;

        System.out.println("Usuario registrado. Ya puedes iniciar sesion.");
    }

    static void iniciarSesion() {

        String correo = leerTexto("Correo: ");
        String contrasena = leerTexto("Contrasena: ");

        for (Usuario u : usuario) {

            if (u.iniciarSesion(correo, contrasena)) {

                usuarioActual = u;

                System.out.println("Bienvenido/a, " + u.nombre + "!");

                return;
            }
        }

        System.out.println("Correo o contrasena incorrectos.");
    }

    // Mascotas

    static void registrarMascota() {

        String nombre = leerTexto("Nombre de la mascota: ");
        String especie = leerTexto("Especie (perro/gato): ");
        String raza = leerTexto("Raza: ");
        String edad = leerTexto("Edad: ");
        String sexo = leerTexto("Sexo (macho/hembra): ");
        float peso = Float.parseFloat(leerTexto("Peso en kg: "));
        String alergias = leerTexto("Alergias (o Ninguna): ");

        Mascota m = new Mascota(
                contadorMascotas,
                nombre,
                especie,
                raza,
                edad,
                sexo,
                peso,
                alergias,
                usuarioActual.idUsuario
        );

        mascota.add(m);
        contadorMascotas++;

        System.out.println("Mascota registrada con ID " + m.idMascota);
    }

    static void verMascotas() {

        boolean hay = false;

        for (Mascota m : mascota) {

            if (m.idUsuario == usuarioActual.idUsuario) {
                m.mostrar();
                hay = true;
            }
        }

        if (!hay) {
            System.out.println("Aun no tienes mascotas registradas.");
        }
    }

    static Mascota elegirMascota() {

        verMascotas();

        int id = leerNumero("Escribe el ID de la mascota: ");

        return buscarMascotaPorID(id);
    }

    static Mascota buscarMascotaPorID(int id) {

        for (Mascota m : mascota) {

            if (m.idMascota == id &&
                    m.idUsuario == usuarioActual.idUsuario) {

                return m;
            }
        }

        System.out.println("Mascota no encontrada.");

        return null;
    }

    // Historial medico

    static void verHistorial() {

        Mascota m = elegirMascota();

        if (m != null) {

            System.out.println("--- Historial medico de " + m.nombre + " ---");

            m.historial.mostrar();
        }
    }

    static void registrarVacuna() {

        Mascota m = elegirMascota();

        if (m != null) {

            String nombre = leerTexto("Nombre de la vacuna: ");
            String fecha = leerTexto("Fecha de aplicacion: ");
            String proxima = leerTexto("Fecha de proxima dosis: ");

            m.historial.registrarVacuna(
                    new Vacuna(nombre, fecha, proxima)
            );

            System.out.println("Vacuna registrada.");
        }
    }

    static void registrarMedicamento() {

        Mascota m = elegirMascota();

        if (m != null) {

            String continuar;

            do {

                String nombre = leerTexto("Nombre del medicamento: ");
                String dosis = leerTexto("Dosis: ");
                String frecuencia = leerTexto(
                        "Frecuencia (ej. cada 12 horas): "
                );

                m.historial.registrarMedicamento(
                        new Medicamento(nombre, dosis, frecuencia)
                );

                System.out.println("Medicamento registrado.");

                System.out.println("\n¿Desea agregar otro medicamento?");
                System.out.println("1. Si");
                System.out.println("2. No");

                continuar = leerTexto("Seleccione una opcion: ");

            } while (continuar.equals("1"));

            System.out.println("Regresando al menu principal...");
        }
    }

    // Recordatorios
    static void crearRecordatorio() {

        Mascota m = elegirMascota();

        if (m != null) {

            String tipo = leerTexto(
                    "Tipo (vacuna/medicamento/cita/banos/alimento): "
            );

            String fecha = leerTexto("Fecha: ");
            String hora = leerTexto("Hora: ");

            recordatorio.add(
                    new Recordatorio(
                            contadorRecordatorios,
                            m.idMascota,
                            tipo,
                            fecha,
                            hora
                    )
            );

            contadorRecordatorios++;

            System.out.println("Recordatorio creado.");
        }
    }

    static void verRecordatorios() {

        boolean hay = false;

        for (Recordatorio r : recordatorio) {

            for (Mascota m : mascota) {

                if (m.idMascota == r.idMascota &&
                        m.idUsuario == usuarioActual.idUsuario) {

                    r.mostrar();
                    hay = true;
                }
            }
        }

        if (!hay) {
            System.out.println("No tienes recordatorios.");
        }
    }

    // MASCOTA PERDIDA

    static void reportarPerdida() {

        Mascota m = elegirMascota();

        if (m != null) {

            String descripcion = leerTexto(
                    "Descripcion (color, collar, etc.): "
            );

            String lugar = leerTexto("Ultima ubicacion: ");

            ReporteMascotaPerdida r = new ReporteMascotaPerdida(
                    contadorReportes,
                    m.idMascota,
                    descripcion,
                    lugar
            );

            reporte.add(r);
            contadorReportes++;

            m.estado = "perdida";

            r.enviarAlerta();

            System.out.println("Reporte publicado.");
        }
    }
// VETERINARIAS

    static void buscarVeterinarias() {

        System.out.println(
                "Veterinarias en " + usuarioActual.ubicacion + ":"
        );

        boolean hay = false;

        for (Veterinaria v : veterinarias) {

            if (v.ubicacion.equalsIgnoreCase(usuarioActual.ubicacion)) {

                v.mostrar();
                hay = true;
            }
        }

        if (!hay) {
            System.out.println(
                    "No hay veterinarias registradas en tu ciudad."
            );
        }
    }

    // ASISTENTE IA

    static void usarAsistente() {

        AsistenteIA ia = new AsistenteIA();

        String comando = leerTexto(
                "Que necesitas? (ej: buscar veterinaria, recordatorios, historial): "
        );

        String tipo = ia.interpretarComando(comando);

        System.out.println("IA: " + ia.generarRespuesta(tipo));

        if (tipo.equals("busqueda")) {
            buscarVeterinarias();
        } else if (tipo.equals("recordatorio")) {
            verRecordatorios();
        } else if (tipo.equals("historial")) {
            verHistorial();
        }
    }

    // Collar inteligente BACKLOG (No disponible)

    static void vincularCollar() {

        Mascota m = elegirMascota();

        if (m != null) {

            if (buscarCollarDeMascota(m.idMascota) != null) {

                System.out.println(
                        "Esta mascota ya tiene un collar registrado."
                );

                return;
            }

            String tipo = leerTexto(
                    "Tipo de collar (QR/GPS): "
            ).toUpperCase();

            String codigo = String.valueOf(m.idMascota);

            Collar c = new Collar(
                    contadorCollares,
                    tipo,
                    codigo
            );

            if (c.vincularCollar(m.idMascota)) {

                c.asignarNombreMascota(m.nombre);

                collares.add(c);
                contadorCollares++;

                System.out.println("Collar vinculado correctamente.");
                System.out.println("Mascota: " + m.nombre);
                System.out.println("ID de mascota: " + m.idMascota);
            }
        }
    }

    static Collar buscarCollarDeMascota(int idMascota) {

        for (Collar c : collares) {

            if (c.idMascota == idMascota) {
                return c;
            }
        }

        return null;
    }

    static void usarCollar() {

        Mascota m = elegirMascota();

        if (m == null) {
            return;
        }

        Collar c = buscarCollarDeMascota(m.idMascota);

        if (c == null) {

            System.out.println("Esta mascota no tiene collar.");
            System.out.println("Usa la opcion 11 para registrar uno.");

            return;
        }

        int opcion = -1;

        while (opcion != 0) {

            System.out.println("\n===== COLLAR INTELIGENTE =====");
            System.out.println("Mascota: " + m.nombre);

            c.mostrar();

            System.out.println("\n1. Ver ubicacion");
            System.out.println("2. Activar GPS");
            System.out.println("3. Desactivar GPS");
            System.out.println("4. Consultar bateria");
            System.out.println("5. Validar membresia");
            System.out.println("6. Consultar perfil por ID de mascota");
            System.out.println("7. Compartir ubicacion");
            System.out.println("8. Desvincular collar");
            System.out.println("0. Volver");

            opcion = leerNumero("Elige una opcion: ");

            if (opcion == 1) {

                System.out.println(
                        c.consultarUbicacion(c.idCollar)
                );

            } else if (opcion == 2) {

                if (c.activarGPS(c.idCollar)) {
                    System.out.println("GPS activado.");
                } else {
                    System.out.println("Este collar no es GPS.");
                }

            } else if (opcion == 3) {

                if (c.desactivarGPS(c.idCollar)) {
                    System.out.println("GPS desactivado.");
                } else {
                    System.out.println("Este collar no es GPS.");
                }

            } else if (opcion == 4) {

                System.out.println(
                        "Bateria: "
                        + c.consultarBateria(c.idCollar) + "%"
                );

            } else if (opcion == 5) {

                if (c.validarMembresia(m.idMascota)) {
                    System.out.println("Membresia valida.");
                } else {
                    System.out.println("Membresia no valida.");
                }

            } else if (opcion == 6) {

                int id = leerNumero(
                        "Ingresa el ID de la mascota: "
                );

                Mascota encontrada = buscarMascotaPorID(id);

                if (encontrada != null) {

                    Collar collarEncontrado =
                            buscarCollarDeMascota(encontrada.idMascota);

                    if (collarEncontrado != null) {

                        System.out.println("\n===== PERFIL DEL COLLAR =====");

                        System.out.println(
                                "Collar " + collarEncontrado.idCollar
                                + " pertenece a la mascota "
                                + encontrada.nombre
                        );

                        encontrada.mostrar();

                    } else {

                        System.out.println(
                                "Esta mascota no tiene collar."
                        );
                    }
                }

            } else if (opcion == 7) {

                int id = leerNumero(
                        "Ingresa el ID de la mascota: "
                );

                Mascota encontrada = buscarMascotaPorID(id);

                if (encontrada != null) {

                    Collar collarEncontrado =
                            buscarCollarDeMascota(encontrada.idMascota);

                    if (collarEncontrado != null) {

                        String ubicacion = leerTexto(
                                "Describe la ubicacion (ej. calle, parque, tiendas cercanas): "
                        );

                        if (collarEncontrado.compartirUbicacion(
                                id, ubicacion)) {

                            System.out.println(
                                    "Ubicacion compartida correctamente."
                            );

                        } else {

                            System.out.println(
                                    "No se pudo compartir la ubicacion."
                            );
                        }

                    } else {

                        System.out.println(
                                "La mascota no tiene collar."
                        );
                    }
                }

            } else if (opcion == 8) {

                if (c.desvincularCollar(c.idCollar)) {

                    collares.remove(c);

                    System.out.println(
                            "Collar desvinculado correctamente."
                    );

                    return;
                }

            } else if (opcion != 0) {

                System.out.println("Opcion no valida.");
            }
        }
    }

    

    static String leerTexto(String mensaje) {

        System.out.print(mensaje);

        return teclado.nextLine();
    }

    static int leerNumero(String mensaje) {

        while (true) {

            try {

                return Integer.parseInt(
                        leerTexto(mensaje)
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Escribe un numero valido."
                );
            }
        }
    }
}