package com.example.demo.entity.usuario;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import com.example.demo.validation.UsuarioInput;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "usuarios", schema = "dbo")
@Getter
@Setter
@NoArgsConstructor
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100)
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede superar 100 caracteres")
    private String nombre;

    @Column(length = 150)
    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El correo no tiene un formato válido")
    private String email;

    @NotNull(message = "El estado es obligatorio")
    private Boolean estado;

    @Column(name = "rol", length = 20)
    @NotBlank(message = "El rol es obligatorio")
    private String rol;

    @Column(name = "pass", length = 100)
    private String passwordHash;

    @Transient
    @NotBlank(message = "La contraseña es obligatoria", groups = UsuarioInput.class)
    @Size(min = 8, max = 72, message = "La contraseña debe tener entre 8 y 72 caracteres", groups = UsuarioInput.class)
    private String password;

}
