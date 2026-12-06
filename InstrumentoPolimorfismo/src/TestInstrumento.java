import java.util.ArrayList;
import java.util.List;

public class TestInstrumento {
    public static void presentar(Instrumento i) {
        System.out.print(i.getNombre());
        i.tocar();
    }

    public static void main(String[] args) {
        Instrumento[] instrumentos = {
                new Guitarra("Guitarra1"),
                new Bateria("Bateria1"),
                new Instrumento("Triángulo")
        };

        for (Instrumento inst : instrumentos) {
            inst.tocar();

            if (inst instanceof Bateria bateria) {
                bateria.golpearPlatillo();
            }
        }

        List<Instrumento> catalogo = new ArrayList<>();
        catalogo.add(new Guitarra("Categoria 1. "));
        catalogo.add(new Bateria("Categoria 2. "));
        catalogo.add(new Instrumento("Categoria 3. "));

        for (Instrumento inst : catalogo) {
            presentar(inst);
        }

        Instrumento guitarraComoInstrumento = new Guitarra("Guitarra modelo 2");
        try {
            Bateria bateriaInvalida = (Bateria) guitarraComoInstrumento;
            bateriaInvalida.golpearPlatillo();
        } catch (ClassCastException e) {
            System.out.println("Excepción capturada correctamente: no se puede convertir Guitarra a Bateria (" + e.getMessage() + ")");
        }
    }
}