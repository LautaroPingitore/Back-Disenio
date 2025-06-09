package models.entities.Estatica.ImportadorHechos;

import models.entities.Hecho;

import java.util.List;

public interface AdapterImportadorDeHechos {
    public List<Hecho> importarHechos(String path);
}
