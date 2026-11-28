
public class Repartidor {
    private String nombreRepartidor;
    private String telefonoRepartidor;
    private String nombreEmpresa;

    public Repartidor(String nombreRepartidor, String telefonoRepartidor, String nombreEmpresa){
        this.nombreRepartidor = nombreRepartidor;
        this.telefonoRepartidor = telefonoRepartidor;
        this.nombreEmpresa = nombreEmpresa;
    }
    public String getNombreRepartidor(){
        return nombreRepartidor;
    }
    public String getNombreEmpresa(){
        return nombreEmpresa;
    }
    public String getTelefonoRepartidor(){
        return telefonoRepartidor;
    }
    public void setNombreRepartidor(String nombreRepartidor){
        this.nombreRepartidor = nombreRepartidor;
    }
    public void setTelefonoRepartidor(String telefonoRepartidor){
        this.telefonoRepartidor = telefonoRepartidor;
    }
    public void setNombreEmpresa(String nombreEmpresa){
        this.nombreEmpresa = nombreEmpresa;
    }

    public String toString(){
        return "Proveedor: " + nombreRepartidor + " (" + nombreEmpresa + ") - Telefono: " + telefonoRepartidor;
    }
}