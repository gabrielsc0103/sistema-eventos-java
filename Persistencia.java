import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class Persistencia {

    private static final String ARQUIVO = "C:\\temp\\events.data";

    public static void salvar(ArrayList<Evento> eventos) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {
            oos.writeObject(eventos);
            System.out.println("Eventos salvos com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao salvar eventos: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<Evento> carregar() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARQUIVO))) {
            return (ArrayList<Evento>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Arquivo não encontrado. Criando nova lista.");
            return new ArrayList<>();
        }
    }
}