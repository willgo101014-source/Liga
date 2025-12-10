package liga;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class LigaEsports {

    private ArrayList<String> competidores;
    private HashMap<String, Integer> partidasGanadas;

    public LigaEsports() {
        competidores = new ArrayList<>();
        partidasGanadas = new HashMap<>();
    }

    

    public void añadirCompetidor(String nombre) {
        competidores.add(nombre);
    }

    public void listarCompetidores() {
        System.out.println("Competidores inscritos:");
        for (String c : competidores) {
            System.out.println("- " + c);
        }
    }

    public void actualizarCompetidor(String antiguo, String nuevo) {
        for (int i = 0; i < competidores.size(); i++) {
            if (competidores.get(i).equals(antiguo)) {
                competidores.set(i, nuevo);
                return;
            }
        }
        System.out.println("No se encontró el competidor: " + antiguo);
    }

    public void eliminarCompetidor(String nombre) {
        competidores.remove(nombre);
    }

    public void eliminarCompetidores(ArrayList<String> nombres) {
        for (String n : nombres) {
            competidores.remove(n);
        }
    }

    // ------------------------
    // CRUD PARTIDAS
    // ------------------------

    public void registrarPartidas(String nombre, int cantidad) {
        partidasGanadas.put(nombre, cantidad);
    }

    public void listarPartidas() {
        System.out.println("Partidas ganadas:");
        for (String c : partidasGanadas.keySet()) {
            System.out.println(c + ": " + partidasGanadas.get(c));
        }
    }

    public void actualizarPartidas(String nombre, int nuevas) {
        if (partidasGanadas.containsKey(nombre)) {
            partidasGanadas.put(nombre, nuevas);
        } else {
            System.out.println("No existe registro de: " + nombre);
        }
    }

    public void eliminarRegistro(String nombre) {
        partidasGanadas.remove(nombre);
    }

    
    public boolean compararRegistros() {

        Iterator<String> itLista = competidores.iterator();
        Iterator<String> itMapa = partidasGanadas.keySet().iterator();

        while (itLista.hasNext()) {
            String jugador = itLista.next();

            if (!partidasGanadas.containsKey(jugador)) {
                return false;
            }
        }

        return true;
    }
}
