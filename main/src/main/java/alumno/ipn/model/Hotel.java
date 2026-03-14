package alumno.ipn.model;

public class Hotel {

    private int id;
    private String nombre;
    private String ciudad;
    private int estrellas;
    private String telefono;

    // Constructor vacío
    public Hotel(){}

    // Constructor sin ID (para guardar)
    public Hotel(String nombre, String ciudad, int estrellas, String telefono){
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.estrellas = estrellas;
        this.telefono = telefono;
    }

    // Constructor completo
    public Hotel(int id, String nombre, String ciudad, int estrellas, String telefono){
        this.id = id;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.estrellas = estrellas;
        this.telefono = telefono;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getCiudad(){
        return ciudad;
    }

    public void setCiudad(String ciudad){
        this.ciudad = ciudad;
    }

    public int getEstrellas(){
        return estrellas;
    }

    public void setEstrellas(int estrellas){
        this.estrellas = estrellas;
    }

    public String getTelefono(){
        return telefono;
    }

    public void setTelefono(String telefono){
        this.telefono = telefono;
    }
}