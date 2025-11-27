// Clase Main con el metodo main para ejecutar el codigo
public class Main {
    public static void main(String[] args) {
        // Se crean 4 empleados con el metodo contratarEmpleado de
        // GestionEmpresa
        GestionEmpresa.contratarEmpleado("Ana", 1500, "Marketing");
        GestionEmpresa.contratarEmpleado("Luis", 1800, "Ventas");
        GestionEmpresa.contratarEmpleado("Carlos", 2000, "IT");
        GestionEmpresa.contratarEmpleado("Marta", 1700, "Recursos Humanos");

        // Se muestra los empleados que esten en la lista de empleados
        GestionEmpresa.mostrarEmpleados();

        // Probamos el metodo calcularNomina
        System.out.println("Nómina total: " + GestionEmpresa.calcularNomina());

        // Probamos el metodo buscarEmpleado
        System.out.println("Buscando a Luis:");
        GestionEmpresa.buscarEmpleado("Luis");

        System.out.println("Buscando a Pedro:");
        GestionEmpresa.buscarEmpleado("Pedro");
    }
}