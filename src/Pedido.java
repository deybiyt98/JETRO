

public class Pedido {
    private int    idPedido;
    private int    idCliente;
    private String fecha;
    private String estado;
    private String observaciones;

    public Pedido() {}

    public Pedido(int idPedido, int idCliente, String fecha,
                  String estado, String observaciones) {
        this.idPedido      = idPedido;
        this.idCliente     = idCliente;
        this.fecha         = fecha;
        this.estado        = estado;
        this.observaciones = observaciones;
    }

    public int    getIdPedido()      { return idPedido; }
    public int    getIdCliente()     { return idCliente; }
    public String getFecha()         { return fecha; }
    public String getEstado()        { return estado; }
    public String getObservaciones() { return observaciones; }

    public void setIdPedido(int id)          { this.idPedido = id; }
    public void setIdCliente(int idCliente)  { this.idCliente = idCliente; }
    public void setFecha(String fecha)       { this.fecha = fecha; }
    public void setEstado(String estado)     { this.estado = estado; }
    public void setObservaciones(String obs) { this.observaciones = obs; }
}