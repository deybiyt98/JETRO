
public class Cliente {
    private int    idCliente;
    private String nombre;
    private String telefono;
    private String correo;
    private String direccion;

    public Cliente() {}

    public Cliente(int idCliente, String nombre, String telefono,
                   String correo, String direccion) {
        this.idCliente = idCliente;
        this.nombre    = nombre;
        this.telefono  = telefono;
        this.correo    = correo;
        this.direccion = direccion;
    }

    public int    getIdCliente()  { return idCliente; }
    public String getNombre()     { return nombre; }
    public String getTelefono()   { return telefono; }
    public String getCorreo()     { return correo; }
    public String getDireccion()  { return direccion; }

    public void setIdCliente(int id)        { this.idCliente = id; }
    public void setNombre(String nombre)    { this.nombre = nombre; }
    public void setTelefono(String tel)     { this.telefono = tel; }
    public void setCorreo(String correo)    { this.correo = correo; }
    public void setDireccion(String dir)    { this.direccion = dir; }
}