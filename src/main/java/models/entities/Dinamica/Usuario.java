package models.entities.Dinamica;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Optional;

@Data
public class Usuario {

    private Long id;
    private String nombre;
    private String email;
    private Integer edad;
    private Rol rol;

    public void creoHecho() {
        if(this.rol.equals(Rol.VISUALIZADOR)){
            this.rol = Rol.CONTRIBUYENTE;
        }
    }

    private Usuario (Builder builder) {
        this.nombre = builder.nombre;
        this.email = builder.email;
        this.edad = builder.edad;

        if(builder.esAdmin) {
            this.rol = Rol.ADMINISTRADOR;
        } else {
            if (nombre == null) {
                this.rol = Rol.ANONIMO;
            } else {
                this.rol = Rol.VISUALIZADOR;
            }
        }
    }

    static public class Builder {
        private String nombre;
        private String email;
        private Integer edad;
        private Boolean esAdmin = false;

        public Builder(String nombre) {
            this.nombre = nombre;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder edad(Integer edad) {
            this.edad = edad;
            return this;
        }

        public Builder admin(Boolean admin) {
            if(admin) this.esAdmin = true;
            return this;
        }

        public Usuario build() {
            return new Usuario(this);
        }
    }
}
