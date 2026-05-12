

public class DetallePedido {
    private int    idDetalle;
    private int    idPedido;
    private int    idProducto;
    private int    cantidad;
    private double precioUnitario;
    private double subtotal;

    public DetallePedido() {}

    public DetallePedido(int idDetalle, int idPedido, int idProducto,
                         int cantidad, double precioUnitario, double subtotal) {
        this.idDetalle      = idDetalle;
        this.idPedido       = idPedido;
        this.idProducto     = idProducto;
        this.cantidad       = cantidad;
        this.precioUnitario = precioUnitario;
        this.subtotal       = subtotal;
    }

    public int    getIdDetalle()      { return idDetalle; }
    public int    getIdPedido()       { return idPedido; }
    public int    getIdProducto()     { return idProducto; }
    public int    getCantidad()       { return cantidad; }
    public double getPrecioUnitario() { return precioUnitario; }
    public double getSubtotal()       { return subtotal; }

    public void setIdDetalle(int id)             { this.idDetalle = id; }
    public void setIdPedido(int idPedido)        { this.idPedido = idPedido; }
    public void setIdProducto(int idProducto)    { this.idProducto = idProducto; }
    public void setCantidad(int cantidad)        { this.cantidad = cantidad; }
    public void setPrecioUnitario(double precio) { this.precioUnitario = precio; }
    public void setSubtotal(double subtotal)     { this.subtotal = subtotal; }
}