package models.entities.Commons;

import lombok.Data;

@Data
public class Multimedia {
    private String descripcion;
    private String url;

    public Multimedia(String descripcion, String url) {
        this.descripcion = descripcion;
        this.url = url;
    }
}
