package ventas;

public class PruebaVentas {
    public static void main(String[] args) {
        var camisa = new Producto("Camisa", 20.00);
        var pantalon = new Producto("Pantalón", 25.00);
        var calcetines = new Producto("Calcetines", 10.00);

        var orden1 = new Orden();
        orden1.agregarProductos(camisa);
        orden1.agregarProductos(pantalon);

        var orden2 = new Orden();
        orden2.agregarProductos(pantalon);
        orden2.agregarProductos(pantalon);
        orden2.agregarProductos(calcetines);

        orden1.mostrarOrden();
        orden2.mostrarOrden();
    }
}
