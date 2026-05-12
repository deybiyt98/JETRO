

public class Producto {
    private int    idProducto;
    private String nombre;
    private String tipo;
    private double precio;
    private String descripcion;
    private String estado;

    public Producto() {}

    public Producto(int idProducto, String nombre, String tipo,
                    double precio, String descripcion, String estado) {
        this.idProducto  = idProducto;
        this.nombre      = nombre;
        this.tipo        = tipo;
        this.precio      = precio;
        this.descripcion = descripcion;
        this.estado      = estado;
    }

    public int    getIdProducto()  { return idProducto; }
    public String getNombre()      { return nombre; }
    public String getTipo()        { return tipo; }
    public double getPrecio()      { return precio; }
    public String getDescripcion() { return descripcion; }
    public String getEstado()      { return estado; }

    public void setIdProducto(int id)       { this.idProducto = id; }
    public void setNombre(String nombre)    { this.nombre = nombre; }
    public void setTipo(String tipo)        { this.tipo = tipo; }
    public void setPrecio(double precio)    { this.precio = precio; }
    public void setDescripcion(String desc) { this.descripcion = desc; }
    public void setEstado(String estado)    { this.estado = estado; }
}