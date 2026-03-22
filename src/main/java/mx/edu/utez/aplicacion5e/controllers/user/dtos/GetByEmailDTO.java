package mx.edu.utez.aplicacion5e.controllers.user.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetByEmailDTO {

    @NotBlank(message = "el email es requerido")
    @Email(message = "formato de correo no valido")
    String email;
}
