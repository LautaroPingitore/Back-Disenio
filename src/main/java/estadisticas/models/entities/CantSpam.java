package estadisticas.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Entity @Table(name = "cantidad_spam")
public class CantSpam extends Estadisticas{
    @Column(name = "cant_spam", nullable = false)
    private Integer cantSpam;

    @Column(name = "cant_no_spam", nullable = false)
    private Integer cantNoSpam;
}
