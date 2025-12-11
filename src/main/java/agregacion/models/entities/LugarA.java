package agregacion.models.entities;

import agregacion.models.dto.LugarDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Entity @Table(name = "lugar_hecho")
public class LugarA {
    @Id @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @Column(name = "latitud", nullable = false)
    private Double latitud;

    @Column(name = "longitud", nullable = false)
    private Double longitud;

    @Column(name = "localidad", nullable = false)
    private String localidad;

    @Column(name = "ciudad", nullable = false)
    private String ciudad;

    @Column(name = "provincia", nullable = false)
    private String provincia;

    @OneToMany(mappedBy = "lugar", fetch = FetchType.LAZY)
    private List<HechoAgregacion> hechos;

    public static LugarA fromDTO(LugarDTO l) {
        LugarA lugar = new LugarA();
        lugar.setLatitud(l.getLatitud());
        lugar.setLongitud(l.getLongitud());
        lugar.setLocalidad(l.getLocalidad());
        lugar.setCiudad(l.getCiudad());
        lugar.setProvincia(l.getProvincia());
        return lugar;
    }

    public Boolean equals(LugarA l) {
        return this.localidad.equalsIgnoreCase(l.getLocalidad()) &&
               this.ciudad.equalsIgnoreCase(l.getCiudad()) &&
               this.provincia.equalsIgnoreCase(l.getProvincia());
    }

    public void curarLugar() {
        if(this.provincia == null) this.provincia = "Desconocida";
        if(this.ciudad == null) this.ciudad = "Desconocida";
        if(this.localidad == null) this.localidad = "Desconocida";
    }
}
