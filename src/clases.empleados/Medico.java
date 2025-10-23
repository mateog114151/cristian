package clases;

public class Medico extends EmpleadoPlanilla {
    private String especialidad;
    private String numConsultorio;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        System.out.print("Ingrese especialidad: ");
        especialidad = entrada.nextLine();
        System.out.print("Ingrese número de consultorio: ");
        numConsultorio = entrada.nextLine();
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Consultorio: " + numConsultorio);
    }

    public String getEspecialidad() { return especialidad; }
}
