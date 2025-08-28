package models.entities.Dinamica;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Date;
import java.util.Optional;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@Entity @Table(name = "usuario")
public class Usuario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "apellido")
    private String apellido;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "contrasenia", nullable = false)
    private String contrasenia;

    @Column(name = "fecha_nacimiento")
    private Date fechaNacimiento;

    @Enumerated(EnumType.STRING)
    @Column(name = "rol", nullable = false)
    private Rol rol;

    public void creoHecho() {
        if(this.rol.equals(Rol.REGISTRADO)){
            this.rol = Rol.CONTRIBUYENTE;
        }
    }

    private Usuario (Builder builder) {
        this.nombre = builder.nombre;
        this.email = builder.email;
        this.fechaNacimiento = builder.fechaNacimiento;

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
        private Date fechaNacimiento;
        private Boolean esAdmin = false;

        public Builder(String nombre, String email,  String contrasenia) {
            this.nombre = nombre;
            this.email = email;
            this.contrasenia = contrasenia;
        }

        public Builder fechaNacimiento(Date fechaNacimiento) {
            this.fechaNacimiento = fechaNacimiento;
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
