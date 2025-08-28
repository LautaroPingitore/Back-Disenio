package models.entities.Dinamica;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity @Table(name = "Etiqueta_Hecho")
public class EtiquetaHecho {
    @Id
    @ManyToOne
    @JoinColumn(name = "hecho_id")
    private HechoDinamica hecho;
}
