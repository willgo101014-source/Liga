
package main;
import java.util.ArrayList;

import liga.LigaEsports;

public class Main {
    public static void main(String[] args) {

        LigaEsports liga = new LigaEsports();

        liga.añadirCompetidor("Juan");
        liga.añadirCompetidor("Ana");
        liga.añadirCompetidor("Luis");

        
        liga.registrarPartidas("Juan", 4);
        liga.registrarPartidas("Ana", 2);
        
        liga.listarCompetidores();
        liga.listarPartidas();

        System.out.println("¿Todos tienen registro? " + liga.compararRegistros());

        
        liga.registrarPartidas("Luis", 7);

        System.out.println("¿Y ahora? " + liga.compararRegistros());

        ArrayList<String> borrar = new ArrayList<>();
        borrar.add("Ana");
        borrar.add("Luis");

        liga.eliminarCompetidores(borrar);

        System.out.println("Competidores tras borrar varios:");
        liga.listarCompetidores();
    }
}
