package clases;

import java.util.Scanner;

public class Persona {
    private String dni;
    private String nombre;
    private String apellido;
    private String fechaNacimiento;
    private String direccion;
    private String ciudadProcedencia;

    Scanner entrada = new Scanner(System.in);

    public void registrarDatos() {
        System.out.print("Ingrese número de DNI: ");
        dni = entrada.nextLine();
        System.out.print("Ingrese nombre: ");
        nombre = entrada.nextLine();
        System.out.print("Ingrese apellido: ");
        apellido = entrada.nextLine();
        System.out.print("Ingrese fecha de nacimiento: ");
        fechaNacimiento = entrada.nextLine();
        System.out.print("Ingrese dirección: ");
        direccion = entrada.nextLine();
        System.out.print("Ingrese ciudad de procedencia: ");
        ciudadProcedencia = entrada.nextLine();
    }

    public void imprimirDatosPersona(String datos) {
        datos += "\nDNI: " + dni +
                 "\nNombre: " + nombre +
                 "\nApellido: " + apellido +
                 "\nFecha de nacimiento: " + fechaNacimiento +
                 "\nDirección: " + direccion +
                 "\nCiudad de procedencia: " + ciudadProcedencia;
        System.out.println(datos);
    }

    // Getters y setters
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getCiudadProcedencia() { return ciudadProcedencia; }
    public void setCiudadProcedencia(String ciudadProcedencia) { this.ciudadProcedencia = ciudadProcedencia; }
}
