package models.entities.ImportadorDeHechos;

import models.entities.Hecho;

import java.util.List;

public class ImportadorDeHechos {
    private AdapterImportadorDeHechos adapter;

    public List<Hecho> importarHechos(String path) {
        return adapter.importarHechos(path);
    }
}
