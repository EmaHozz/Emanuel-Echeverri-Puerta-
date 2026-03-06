public class Producto {

    private String nombre;
    private double precio;
    private boolean oferta;

    public Producto() {
    }

    public Producto(String nombre, double precio, boolean oferta) {
        this.nombre = nombre;
        this.precio = precio;
        this.oferta = oferta;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public boolean isOferta() {
        return oferta;
    }
    public void setOferta(boolean oferta) {
        this.oferta = oferta;
    }
}