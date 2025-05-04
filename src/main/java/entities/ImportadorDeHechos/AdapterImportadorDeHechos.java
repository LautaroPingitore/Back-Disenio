package entities.ImportadorDeHechos;

import entities.Hecho;

import java.util.List;

public interface AdapterImportadorDeHechos {
    public List<Hecho> importarHechos(String path);
}
