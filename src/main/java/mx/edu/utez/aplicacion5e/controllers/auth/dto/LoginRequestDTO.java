package mx.edu.utez.aplicacion5e.controllers.auth.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequestDTO {

    @NotBlank(message = "El username es requerido")
    private String username;
    @NotBlank(message = "La contraseña es requerida")
    private String password;
}
