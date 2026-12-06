public class Instrumento {
    protected String nombre;

    //Constructor
    public Instrumento(String nombre) {
        this.nombre = nombre;
    }

    //Getter y Setter
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    //Metodo tocar.
    public void tocar(){
        System.out.println("Tocar: " + nombre);
    }
    //toString()
    @Override
    public String toString() {
        return "Instrumento{" +
                "nombre='" + nombre + '\'' +
                '}';
    }
}
