public class Guitarra extends Instrumento{
    //Constructor
    public Guitarra(String nombre) {
        super(nombre);
    }

    //Sobreescribir Tocar()
    @Override
    public void tocar() {
        System.out.println("Tocar guitarra." + nombre);
        super.tocar();
    }
}
