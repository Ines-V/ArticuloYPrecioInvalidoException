public class Articulo {
    private String nombre;
    private double precio;

    //Constructor
    public Articulo(String nombre, double precio) {
        this.nombre = nombre;
        actualizarPrecio(precio);
    }

    //Getter y setter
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

    public void actualizarPrecio(double newPrecio){
        if(newPrecio<0){
            throw new PrecioInvalidoException("El precio no puede ser negativo.");
        }
        this.precio=newPrecio;
    }
    //toString()
    @Override
    public String toString() {
        return "Articulo{" +
                "nombre='" + nombre + '\'' +
                ", precio=" + precio +
                '}';
    }
}
