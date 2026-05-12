
public class Pago {
    private int    idPago;
    private int    idVenta;
    private String fechaPago;
    private String metodoPago;
    private double monto;
    private String referencia;

    public Pago() {}

    public Pago(int idPago, int idVenta, String fechaPago,
                String metodoPago, double monto, String referencia) {
        this.idPago     = idPago;
        this.idVenta    = idVenta;
        this.fechaPago  = fechaPago;
        this.metodoPago = metodoPago;
        this.monto      = monto;
        this.referencia = referencia;
    }

    public int    getIdPago()     { return idPago; }
    public int    getIdVenta()    { return idVenta; }
    public String getFechaPago()  { return fechaPago; }
    public String getMetodoPago() { return metodoPago; }
    public double getMonto()      { return monto; }
    public String getReferencia() { return referencia; }

    public void setIdPago(int id)            { this.idPago = id; }
    public void setIdVenta(int idVenta)      { this.idVenta = idVenta; }
    public void setFechaPago(String f)       { this.fechaPago = f; }
    public void setMetodoPago(String metodo) { this.metodoPago = metodo; }
    public void setMonto(double monto)       { this.monto = monto; }
    public void setReferencia(String ref)    { this.referencia = ref; }
}