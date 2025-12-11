package dinamica.models.entities;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Date;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@Entity @Table(name = "usuario")
public class Usuario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre_usuario", nullable = false)
    private String nombreUsuario;

    @Column(name = "email", nullable = false, unique = true)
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
        this.nombreUsuario = builder.nombreUsuario;
        this.email = builder.email;
        this.contrasenia = builder.contrasenia;
        this.fechaNacimiento = builder.fechaNacimiento;
        this.rol = Rol.REGISTRADO;
    }

    static public class Builder {
        private String nombreUsuario;
        private String email;
        private String contrasenia;
        private Date fechaNacimiento = null;

        public Builder(String nombreUsuario, String email,  String contrasenia) {
            this.nombreUsuario = nombreUsuario;
            this.email = email;
            this.contrasenia = contrasenia;
        }

        public Builder fechaNacimiento(Date fechaNacimiento) {
            if(fechaNacimiento == null) return this;
            this.fechaNacimiento = fechaNacimiento;
            return this;
        }

        public Usuario build() {
            return new Usuario(this);
        }
    }
}
