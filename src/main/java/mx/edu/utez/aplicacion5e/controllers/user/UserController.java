package mx.edu.utez.aplicacion5e.controllers.user;

import jakarta.validation.Valid;
import mx.edu.utez.aplicacion5e.controllers.user.dtos.CreateUserDTO;
import mx.edu.utez.aplicacion5e.controllers.user.dtos.GetByEmailDTO;
import mx.edu.utez.aplicacion5e.controllers.user.dtos.UpdateUserDTO;
import mx.edu.utez.aplicacion5e.controllers.user.dtos.UserForClientDTO;
import mx.edu.utez.aplicacion5e.models.user.BeanUser;
import mx.edu.utez.aplicacion5e.services.user.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@CrossOrigin({"*"})
public class UserController {
    private UserService  userService;

    public UserController (UserService userService){
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserForClientDTO>> getUsers(){
        return new ResponseEntity<>(userService.getUsers(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserForClientDTO> getUserById(
            @PathVariable Long id
    ){
        return new ResponseEntity<>(userService.getUserById(id), HttpStatus.OK) ;
    }

    @PostMapping("/email")
    public ResponseEntity<UserForClientDTO> getUserByEmail(
            @Valid @RequestBody GetByEmailDTO getByEmailDTO
            ){
        return new ResponseEntity<>(userService.getUserByEmail(getByEmailDTO),
                HttpStatus.OK) ;
    }

    @PostMapping
    public ResponseEntity<UserForClientDTO> createUser(
            @Valid @RequestBody CreateUserDTO payload
            ){
        return new ResponseEntity<>(userService.createUser(payload),
                HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<UserForClientDTO> updateUser(
            @RequestBody UpdateUserDTO payload
            ){
        return new ResponseEntity<>(userService.updateUser(payload),
                HttpStatus.OK);
    }

}
