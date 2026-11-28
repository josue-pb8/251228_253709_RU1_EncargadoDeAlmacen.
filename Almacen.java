
public class Almacen {
    private Producto [] inventario;
    private int contadorProducto;

    public Almacen(int capacidad){
        this.contadorProducto = 0;
        this.inventario = new Producto[capacidad];
    }
    public boolean registrarProducto(Producto productoNuevo){
        if (contadorProducto < inventario.length) {
            inventario[contadorProducto] = productoNuevo;
            contadorProducto ++;
            return true;
        }else{
            System.out.println("-> Error: El almacén está lleno. No se pudo registrar el producto.");
            return false;
        }
    }
    public boolean cambiarRepartidor(String nombreBuscador, Repartidor nuevoRepartidor){
        for(int i = 0; i < contadorProducto; i++){
            if (inventario[i].getNombreProducto().equalsIgnoreCase(nombreBuscador)) {
                inventario[i].setRepartidor(nuevoRepartidor);
                System.out.println("-> El repartidor del producto " + nombreBuscador + " ha sido actualizado.");
                return true;
            }
        }
        return false;
    }

    // Genera el reporte de ENTRADA DE PRODUCTOS con los productos registrados
    public void generarReporteEntrada(){
        System.out.println("\n--- REPORTE: ENTRADA DE PRODUCTOS (" + contadorProducto + "/" + inventario.length + ") ---");
        if (contadorProducto == 0) {
            System.out.println("-> No hay productos registrados.");
            return;
        }
        for(int i = 0; i < contadorProducto; i++){
            System.out.println((i + 1) + ". " + inventario[i]);
        }
    }
}
