package clases;

public class EmpleadoPlanilla extends Empleado {
    private double salarioMensual;
    private double porcentajeAdicionalHoraExtra;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        System.out.print("Ingrese salario mensual: ");
        salarioMensual = Double.parseDouble(entrada.nextLine());
        System.out.print("Ingrese porcentaje adicional por hora extra: ");
        porcentajeAdicionalHoraExtra = Double.parseDouble(entrada.nextLine());
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Salario mensual: " + salarioMensual);
        System.out.println("Porcentaje adicional hora extra: " + porcentajeAdicionalHoraExtra + "%");
    }
}
