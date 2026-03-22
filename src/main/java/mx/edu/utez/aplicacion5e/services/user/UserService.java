package mx.edu.utez.aplicacion5e.services.user;

import mx.edu.utez.aplicacion5e.controllers.user.dtos.CreateUserDTO;
import mx.edu.utez.aplicacion5e.controllers.user.dtos.GetByEmailDTO;
import mx.edu.utez.aplicacion5e.controllers.user.dtos.UpdateUserDTO;
import mx.edu.utez.aplicacion5e.controllers.user.dtos.UserForClientDTO;
import mx.edu.utez.aplicacion5e.error.errorTypes.CustomAtributeAlreadyExist;
import mx.edu.utez.aplicacion5e.error.errorTypes.CustomNotContentException;
import mx.edu.utez.aplicacion5e.error.errorTypes.CustomNotFoundException;
import mx.edu.utez.aplicacion5e.mappers.UserMapper;
import mx.edu.utez.aplicacion5e.models.students.StudentRepository;
import mx.edu.utez.aplicacion5e.models.user.BeanUser;
import mx.edu.utez.aplicacion5e.models.user.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private UserRepository userRepository;
    private UserMapper userMapper;
    private StudentRepository  studentRepository;

    public UserService(
            UserRepository userRepository,
            UserMapper userMapper,
            StudentRepository studentRepository
    ){
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.studentRepository = studentRepository;
    }

    // transaccional con readOnly para optimizar las funciones/servicios
    // que son de solo consulta
    @Transactional(readOnly = true)
    public List<UserForClientDTO> getUsers (){
        // users es la lista con las entidades de user en mi bd
        List<BeanUser> users = userRepository.findAll();

        if(users.isEmpty()){
            throw new CustomNotContentException("No hay usuarios");
        }

        // lista a llenar con los datos de las entidades originales
        // la lista esta vacia en este punto
        return userMapper.usersToUsersDto(users);
    }

    @Transactional(readOnly = true)
    public UserForClientDTO getUserById(Long id){
        Optional<BeanUser> user = userRepository.findById(id);

        if(user.isEmpty()){
            throw  new CustomNotFoundException("Usuario con el id "+id+" no existe");
        }

        return userMapper.userToUserDto(user.get());
    }

    @Transactional(readOnly = true)
    public UserForClientDTO getUserByEmail(GetByEmailDTO payload){
        BeanUser user = userRepository.findByEmail(payload.getEmail());
        return userMapper.userToUserDto(user);
    }

    // trnasaccional para asegurar la integridad de mis datos en caso
    // de excepcion tirando todos los cambios que haya echo este servicio
    // para atras (como si no se ubieran hecho)
    @Transactional(rollbackFor = Exception.class)
    public UserForClientDTO createUser(CreateUserDTO payload){
        // validaciones para crear un usuario

        // buscar si existe algun usario con ese username en mi base de datos
        BeanUser userByUsername = userRepository.findByUsername(payload.getUsername());

        // si el usuario existe (diferente null)
        if(userByUsername != null){
            throw new CustomAtributeAlreadyExist("Ese username ya esta registrado");
        }

        // buscar si existe un usario con ese correo
        BeanUser userByEmail = userRepository.findByEmail(payload.getEmail());
       // si existe mandar excepcion para notificar esto
        if(userByEmail != null){
            throw new CustomAtributeAlreadyExist("Ese email ya esta registrado");
        }

        // mapear los datos del dto de creacion a una entidad usuario que podamos registrar
        BeanUser newUser = userMapper.createUserToBean(payload);

        return userMapper.userToUserDto(userRepository.saveAndFlush(newUser));
    }

    public UserForClientDTO updateUser(UpdateUserDTO payload){
        // buscaar al usuario  que vamos a actualizar
        Optional<BeanUser> user = userRepository.findById(payload.getId());

        // si el cliente mando datos del email
        if(payload.getEmail() != null){
            // vamos a remplazar el dato de email de la base de datos
            // por el nuevo que mando el cliente
            user.get().setEmail(payload.getEmail());
        }

        if( payload.getUsername() != null){
            user.get().setUsername(payload.getUsername());
        }

        return userMapper.userToUserDto(userRepository.saveAndFlush(user.get()));
    }

}
