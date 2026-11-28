import java.util.Scanner;

public class TiendaSistema {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Almacen miAlmacen = new Almacen(10);
        int opcion = 0;

        do {
            System.out.println("\n=== MENÚ DE GESTIÓN DE ALMACÉN ===");
            System.out.println("1. Registrar entrada de producto");
            System.out.println("2. Generar reporte de ENTRADA DE PRODUCTOS");
            System.out.println("3. Cambiar proveedor de un producto");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            if (teclado.hasNextInt()) {
                opcion = teclado.nextInt();
                teclado.nextLine();
            } else {
                System.out.println("-> Por favor, ingrese un número válido.");
                teclado.nextLine();
                continue;
            }

            switch (opcion) {
                case 1:
                    String respuesta;
                    do {
                        System.out.println("\n--- Registrar entrada de producto ---");
                        System.out.print("Ingrese el nombre del producto: ");
                        String nombreProducto = teclado.nextLine();

                        System.out.print("Ingrese el stock del producto: ");
                        int stock = teclado.hasNextInt() ? teclado.nextInt() : 0;                        
                        teclado.nextLine();

                        System.out.print("Ingrese el precio de compra: ");
                        double precio = teclado.hasNextDouble() ? teclado.nextDouble() : 0.0;
                        teclado.nextLine();

                        System.out.print("Ingrese el nombre del repartidor: ");
                        String nombreRepartidor = teclado.nextLine();

                        System.out.print("Ingrese el teléfono de contacto: ");
                        String telefono = teclado.nextLine();

                        System.out.print("Ingrese el nombre de la empresa: ");
                        String empresa = teclado.nextLine();

                        Repartidor repartidor = new Repartidor(nombreRepartidor, telefono, empresa);
                        Producto producto = new Producto(nombreProducto, stock, precio, repartidor);

                        if (miAlmacen.registrarProducto(producto)) {
                            System.out.println("-> Producto registrado. Se genera el reporte de entrada:");
                            miAlmacen.generarReporteEntrada();
                        } else {
                            break;
                        }

                        System.out.print("¿Deseas registrar otro producto? (s/n): ");
                        respuesta = teclado.nextLine();

                    } while (respuesta.equalsIgnoreCase("s"));
                    break;

                case 2:
                    miAlmacen.generarReporteEntrada();
                    break;

                case 3:
                    System.out.println("\n--- Cambiar repartidor de un producto ---");
                    System.out.print("Ingrese el nombre del producto: ");
                    String nombreBuscar = teclado.nextLine();

                    System.out.print("Ingrese el nombre del nuevo repartidor: ");
                    String nuevoNombre = teclado.nextLine();

                    System.out.print("Ingrese el teléfono de contacto: ");
                    String nuevoTelefono = teclado.nextLine();

                    System.out.print("Ingrese el nombre de la nueva empresa: ");
                    String nuevaEmpresa = teclado.nextLine();

                    Repartidor nuevoRepartidor = new Repartidor(nuevoNombre, nuevoTelefono, nuevaEmpresa);

                    if (miAlmacen.cambiarRepartidor(nombreBuscar, nuevoRepartidor)) {
                        System.out.println("Proveedor actualizado. Reporte de entrada:");
                        miAlmacen.generarReporteEntrada();
                    } else {
                        System.out.println("No se pudo actualizar: el producto no existe.");
                    }
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        teclado.close();
    }
}