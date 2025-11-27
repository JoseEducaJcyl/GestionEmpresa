public class GestionEmpresa {
    // Atributps de la clase.
    private static Empleado[] empleados = new Empleado[10];
    private static int contador = 0;

    // Método para contratar nuevos empleados
    public static void contratarEmpleado(String nombre, double salario, String departamento) {
        if (contador < empleados.length) {
            empleados[contador] = new Empleado(nombre, salario, departamento);
            contador++;
        } else {
            System.out.println("No se pueden añadir más empleados.");
        }
    }

    // Mostrar la lista de empleados
    public static void mostrarEmpleados() {
        System.out.println("Lista de empleados");
        for (int i = 0; i < contador; i++) {
            System.out.println(empleados[i]);
        }
    }

    // Calcular nómina total
    public static double calcularNomina() {
        double total = 0;
        for (int i = 0; i < contador; i++) {
            total += empleados[i].getSalario();
        }
        return total;
    }
    // Buscar empleados por nombre
    public static void buscarEmpleado(String nombre) {
        boolean encontrado = false;
        for (int i = 0; i < contador; i++) {
            if (empleados[i].getNombre().equalsIgnoreCase(nombre)) {
                System.out.println("Empleado encontrado: " + empleados[i]);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No existe ningún empleado con ese nombre.");
        }
    }
}
