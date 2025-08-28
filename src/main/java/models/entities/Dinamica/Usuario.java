package models.entities.Dinamica;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Optional;

@Data
public class Usuario {

    private Long id;
    private String nombre;
    private String email;
    private String contrasenia;
    private Integer edad;

    // @Enumerated(EnumType.STRING)
    private Rol rol;

    public void creoHecho() {
        if(this.rol.equals(Rol.REGISTRADO)){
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
            this.rol = Rol.REGISTRADO;
        }
    }

    static public class Builder {
        private String nombre;
        private String email;
        private String contrasenia;
        private Integer edad;
        private Boolean esAdmin = false;

        public Builder(String nombre, String email,  String contrasenia) {
            this.nombre = nombre;
            this.email = email;
            this.contrasenia = contrasenia;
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
