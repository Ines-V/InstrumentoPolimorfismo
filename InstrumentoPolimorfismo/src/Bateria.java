public class Bateria extends Instrumento{
    //Constructor
    public Bateria(String nombre) {
        super(nombre);
    }

    //Sobreescribir metodo Tocar()
    @Override
    public void tocar() {
        System.out.println("Marcando el ritmo con la batería: " + nombre);
        super.tocar();
    }

    //Metodo propio
    public void golpearPlatillo(){
        System.out.println("Golpear platillos de: " + nombre);
    }
}
