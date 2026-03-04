public class obj {
    private String Nombre;
    private double Precio;
    private boolean Oferta;

    public obj(String nombre, double precio, boolean oferta) {
        Nombre = nombre;
        Precio = precio;
        Oferta = oferta;
    }

    public obj() {
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public double getPrecio() {
        return Precio;
    }

    public void setPrecio(double precio) {
        Precio = precio;
    }

    public boolean getOferta() {
        return Oferta;
    }

    public void setOferta(boolean oferta) {
        Oferta = oferta;
    }

}
