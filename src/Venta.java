
public class Venta {
    private int    idVenta;
    private int    idPedido;
    private String fechaVenta;
    private double total;
    private String estado;

    public Venta() {}

    public Venta(int idVenta, int idPedido, String fechaVenta,
                 double total, String estado) {
        this.idVenta    = idVenta;
        this.idPedido   = idPedido;
        this.fechaVenta = fechaVenta;
        this.total      = total;
        this.estado     = estado;
    }

    public int    getIdVenta()    { return idVenta; }
    public int    getIdPedido()   { return idPedido; }
    public String getFechaVenta() { return fechaVenta; }
    public double getTotal()      { return total; }
    public String getEstado()     { return estado; }

    public void setIdVenta(int id)        { this.idVenta = id; }
    public void setIdPedido(int idPedido) { this.idPedido = idPedido; }
    public void setFechaVenta(String f)   { this.fechaVenta = f; }
    public void setTotal(double total)    { this.total = total; }
    public void setEstado(String estado)  { this.estado = estado; }
}