package models.entities.Commons;

import lombok.Getter;
import lombok.Setter;

@Getter
public class TipoHecho {
    @Setter
    private Long id;
    private String tipoHecho;

    public TipoHecho(String tipoHecho) {
        this.tipoHecho = tipoHecho;
    }
}
