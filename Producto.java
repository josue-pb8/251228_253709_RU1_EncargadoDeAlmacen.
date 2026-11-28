
public class Producto {
    private String nombreProducto;
    private int Stock;
    private double precioProducto;

    private Repartidor repartidor;

    public Producto(String nombreProducto, int Stock, double precioProducto, Repartidor repartidor){
        this.nombreProducto = nombreProducto;
        this.Stock = Stock;
        this.precioProducto = precioProducto;
        this.repartidor = repartidor;
    }
    //Creamos metodos Get
    public String getNombreProducto(){
        return nombreProducto;
    }
    public int getStock(){
        return Stock;
    }
    public double getPrecioProducto(){
        return precioProducto;
    }
    public Repartidor getRepartidor(){
        return repartidor;
    }

    //Creamos metodos Set
    public void setNombreProducto(String nombreProducto){
        this.nombreProducto = nombreProducto;
    }
    public void setStock(int Stock){
        this.Stock = Stock;
    }
    public void setPrecioProducto(double precioProducto){
        this.precioProducto = precioProducto;
    }
    public void setRepartidor(Repartidor nuevoRepartidor){
        this.repartidor = nuevoRepartidor;
    }

    public String toString(){
        String datos = "Producto: " + nombreProducto + " | Stock: " + Stock + " | Precio de compra: $" + precioProducto;
        if (repartidor == null){
            return datos + " | Sin proveedor asignado";
        }
        return datos + " | " + repartidor;
    }
}
