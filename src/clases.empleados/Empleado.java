package clases;

public class Empleado extends Persona {
    private String codigoEmpleado;
    private int numHorasExtras;
    private String fechaIngreso;
    private String area;
    private String cargo;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        System.out.print("Ingrese código de empleado: ");
        codigoEmpleado = entrada.nextLine();
        System.out.print("Ingrese número de horas extras: ");
        numHorasExtras = Integer.parseInt(entrada.nextLine());
        System.out.print("Ingrese fecha de ingreso: ");
        fechaIngreso = entrada.nextLine();
        System.out.print("Ingrese área: ");
        area = entrada.nextLine();
        System.out.print("Ingrese cargo: ");
        cargo = entrada.nextLine();
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Código empleado: " + codigoEmpleado);
        System.out.println("Horas extras: " + numHorasExtras);
        System.out.println("Fecha ingreso: " + fechaIngreso);
        System.out.println("Área: " + area);
        System.out.println("Cargo: " + cargo);
    }

    public String getCodigoEmpleado() { return codigoEmpleado; }
}
