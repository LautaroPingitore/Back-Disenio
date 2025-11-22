package agregacion.models.entities;

import jakarta.persistence.*;
import agregacion.models.entities.Consenso.ConsensoBasico;
import agregacion.models.entities.Criterios.CriterioDePertenencia;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

@Getter @Setter
@NoArgsConstructor
@Entity @Table(name = "coleccion")
public class Coleccion {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "titulo", unique = true, nullable = false, columnDefinition = "VARCHAR(64)")
    private String titulo;

    @Column(name = "descripcion", nullable = false, columnDefinition = "TEXT")
    private String descripcion;

    @ElementCollection
    @CollectionTable(name = "coleccion_fuentes", joinColumns = @JoinColumn(name = "coleccion_id"))
    @Enumerated(EnumType.STRING)
    private List<CargaOrigen> fuentes;

    @ManyToMany
    @JoinTable(
            name = "hecho_coleccion",
            joinColumns = @JoinColumn(name = "coleccion_id",
                    referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "hecho_id",
                    referencedColumnName = "id")
    )
    private List<HechoAgregacion> hechos;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<CriterioDePertenencia> criterios;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JoinColumn(name = "metodo_consenso_id", referencedColumnName = "id")
    private ConsensoBasico metodoConsenso;

    @Column(name = "eliminado", nullable = false)
    private Boolean eliminado;

    @Column(name = "fecha_carga", nullable = false)
    private Date fechaCarga;

    public Boolean estaEnColeccion(Long id) {
        return this.hechos.stream().anyMatch(h -> h.getId().equals(id));
    }

    public List<HechoAgregacion> getHechosDisponibles() {
        return hechos.stream()
                .filter(HechoAgregacion::getEstaDisponible)
                .toList();
    }

    public void agregarCriterio(CriterioDePertenencia criterio) {
        criterios.add(criterio);
    }
    public void eliminarCriterio(CriterioDePertenencia criterio) {
        criterios.remove(criterio);
    }

    public void agregarHecho(HechoAgregacion hecho) {
        if (hechos == null) {
            hechos = new ArrayList<>();
        }

        if (hecho.getEstaDisponible()) {
            hechos.add(hecho);
        }
    }

    public void sacarDeColeccion(Long idHecho) {
        hechos.removeIf(h -> h.getId().equals(idHecho));
    }

    public void eliminarHecho(Long idHecho) {
        hechos.stream()
                .filter(h -> h.getId().equals(idHecho))
                .findFirst().ifPresent(hecho -> hecho.setEstaDisponible(false));
    }

    public Boolean cumpleTodosLosCriterios(HechoAgregacion hecho) {
        return criterios.stream().allMatch(c -> c.cumpleConElCriterio(hecho));
    }

    public List<HechoAgregacion> hechosQueCumplenCriterios() {
        return hechos.stream()
                .filter(hechoAgregacion -> this.fuentes.contains(hechoAgregacion.getCargaOrigen()))
                .filter(this::cumpleTodosLosCriterios)
                .distinct()
                .toList();
    }

    public void refactorizarHechosQueCumplenCriterios() {
        this.setHechos(new ArrayList<>(this.hechosQueCumplenCriterios()));
    }

    public List<HechoAgregacion> getHechosPorTitulo(String titulo) {
        return hechos.stream()
                .filter(h -> h.getEstaDisponible() && h.getTitulo().equalsIgnoreCase(titulo))
                .toList();
    }

    private Coleccion(Builder builder) {
        this.titulo = builder.titulo;
        this.descripcion = builder.descripcion;
        this.fuentes = builder.fuentes;
        this.hechos = builder.hechos != null ? builder.hechos : new ArrayList<>();
        this.criterios = builder.criterios != null ? builder.criterios : new ArrayList<>();
        this.metodoConsenso = builder.metodoConsenso;
        this.eliminado = false;
        this.fechaCarga = new Date(System.currentTimeMillis());
    }

    public static class Builder {
        // Obligatorios
        private final String titulo;
        private final String descripcion;
        private final List<CargaOrigen> fuentes;

        // Opcional
        private List<HechoAgregacion> hechos;
        private List<CriterioDePertenencia> criterios;
        private ConsensoBasico metodoConsenso;

        public Builder(String titulo, String descripcion, List<CargaOrigen> fuentes) {
            this.titulo = titulo;
            this.descripcion = descripcion;
            this.fuentes = fuentes;
        }

        public Builder hechos(List<HechoAgregacion> hechos) {
            this.hechos = hechos;
            return this;
        }

        public Builder criterios(List<CriterioDePertenencia> criterios) {
            this.criterios = criterios;
            return this;
        }

        public Builder metodoConsenso(ConsensoBasico metodoConsenso) {
            this.metodoConsenso = metodoConsenso;
            return this;
        }

        public Coleccion build() {
            return new Coleccion(this);
        }
    }
}