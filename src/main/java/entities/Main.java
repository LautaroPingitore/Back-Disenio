package entities;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Administrador admin = new Administrador("Pepita");
        List<Hecho> listaHechos = new ArrayList<Hecho>(admin.importarHechos("desastres_tecnologicos_argentina.csv"));

        for(Hecho hecho : listaHechos) {
            System.out.println(hecho);
            System.out.println("\n");
        }

    }
}