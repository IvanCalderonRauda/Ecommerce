package com.icodeap.ecommerce.infrastructure.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserDTO {
    private Integer id;

    @NotBlank(message = "El usuario no puede estar vacío")
    @Size(min = 4, max = 12, message = "El usuario debe tener entre 4 y 12 caracteres")
    private String username;

    @NotBlank(message = "Los nombres no pueden estar vacíos")
    private String firstName;

    @NotBlank(message = "Los apellidos no pueden estar vacíos")
    private String lastName;

    @NotBlank(message = "El email no puede estar vacío")
    @Email(message = "El email no tiene un formato válido")
    private String email;

    @NotBlank(message = "La dirección no puede estar vacía")
    private String address;

    @NotBlank(message = "El teléfono no puede estar vacío")
    private String cellphone;

    @NotBlank(message = "La contraseña no puede estar vacía")
    @Size(min = 8, max = 20, message = "La contraseña debe tener entre 8 y 20 caracteres")
    private String password;
}
