package clases;

public class EmpleadoEventual extends Empleado {
    private double honorariosPorHora;
    private String fechaTerminoContrato;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        System.out.print("Ingrese honorarios por hora: ");
        honorariosPorHora = Double.parseDouble(entrada.nextLine());
        System.out.print("Ingrese fecha término de contrato: ");
        fechaTerminoContrato = entrada.nextLine();
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Honorarios por hora: " + honorariosPorHora);
        System.out.println("Fecha término contrato: " + fechaTerminoContrato);
    }
}
