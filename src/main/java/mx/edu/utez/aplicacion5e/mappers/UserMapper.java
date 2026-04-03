package mx.edu.utez.aplicacion5e.mappers;

import mx.edu.utez.aplicacion5e.controllers.user.dtos.CreateUserDTO;
import mx.edu.utez.aplicacion5e.controllers.user.dtos.UserForClientDTO;
import mx.edu.utez.aplicacion5e.models.user.BeanUser;
import mx.edu.utez.aplicacion5e.models.user.ENUM_ROLE;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserMapper {

    private PasswordEncoder passwordEncoder;

    public UserMapper(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    // funcion para convertir una entidad de user en userforclientDTO
    public UserForClientDTO userToUserDto(BeanUser user){
        return new UserForClientDTO(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.isEnabled()
        );
    }

    // funcion que transforma un listado de la entidad de bean user en una lista de userforclientDTO
    public List<UserForClientDTO> usersToUsersDto(List<BeanUser> users){
        List<UserForClientDTO> usersDto = new ArrayList<>();

        for (BeanUser user : users) {
            usersDto.add(userToUserDto(user));
        }

        return usersDto;
    }

    public BeanUser createUserToBean(CreateUserDTO payload){
        BeanUser newUser = new BeanUser();

        newUser.setUsername(payload.getUsername());
        newUser.setPassword(passwordEncoder.encode(payload.getPassword()));
        newUser.setEmail(payload.getEmail());
        newUser.setEnabled(true);
        newUser.setRole(ENUM_ROLE.USER);

        return newUser;
    }
}
