package ventas;

public class Producto {
    private static int contadorProductos =0;
    private String nombre;
    private double precio;
    private final int idProducto;

    public Producto(String nombre, double precio){
        this.nombre = nombre;
        this.precio = precio;
        this.idProducto = ++Producto.contadorProductos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString(){
        return "Producto{"+"idProducto= "+this.idProducto+", nombre: "+this.nombre+", precio= "+this.precio;
    }
}
