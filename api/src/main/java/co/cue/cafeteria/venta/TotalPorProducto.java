package co.cue.cafeteria.venta;

/** Total de unidades e ingresos vendidos por producto (I4). */
public record TotalPorProducto(String producto, long unidades, long total) {
}
