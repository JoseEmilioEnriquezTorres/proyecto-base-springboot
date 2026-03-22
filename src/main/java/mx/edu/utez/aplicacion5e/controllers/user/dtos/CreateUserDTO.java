package mx.edu.utez.aplicacion5e.controllers.user.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateUserDTO {
    @NotBlank(message = "El username es requerido")
    @Size(min = 4, max = 25, message = "El usuername debe de tener entre 4 a 25 caracteres")
    private String username;

    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,}$", message = "\"La contraseña debe tener al menos 8 caracteres y ser alfanumérica\"")
    private String password;

    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,}$", message = "\"La contraseña debe tener al menos 8 caracteres y ser alfanumérica\"")
    private String confirmPassword;

    @NotBlank(message = "el email es requerido")
    @Email(message = "formato de correo no valido")
    private String email;
}
