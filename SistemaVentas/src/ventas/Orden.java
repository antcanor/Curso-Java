package ventas;

public class Orden {
    private static final int MAX_PRODUCTOS=10;

    private static int contadorOrdenes;

    private final int idOrden;
    private Producto[] productos;
    private int cantidadProductos;

    public Orden(){
        this.idOrden = ++Orden.contadorOrdenes;
        this.productos = new Producto[MAX_PRODUCTOS];
    }

    public void agregarProductos(Producto producto){
        if(cantidadProductos < MAX_PRODUCTOS){
            this.productos[cantidadProductos++] = producto;
        } else {
            System.out.println("Se ha superado el máximo de la orden");
        }
    }

    public double calcularTotal(){
        double total = 0;
        for (int i = 0; i < cantidadProductos; i++){
            total += this.productos[i].getPrecio();
        }
        return total;
    }

    public void mostrarOrden(){
        System.out.println("Orden " + this.idOrden + "\n{");
        System.out.println("\tTotal de la Orden: "+ calcularTotal()+"€");
        for (int i = 0; i < cantidadProductos; i++){
            System.out.println("\t\t"+this.productos[i]);
        }
        System.out.println("}");
    }



}
