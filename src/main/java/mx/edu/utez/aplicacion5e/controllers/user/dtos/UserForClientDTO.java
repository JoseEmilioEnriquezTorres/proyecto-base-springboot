package mx.edu.utez.aplicacion5e.controllers.user.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UserForClientDTO {
    private Long id;
    private String username;
    private String email;
    private boolean enabled;
}
