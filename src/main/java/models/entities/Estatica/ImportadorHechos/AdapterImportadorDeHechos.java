package models.entities.Estatica.ImportadorHechos;

import models.entities.Estatica.HechoEstatica;

import java.util.List;

public interface AdapterImportadorDeHechos {
    public List<HechoEstatica> importarHechos(String path);
}
