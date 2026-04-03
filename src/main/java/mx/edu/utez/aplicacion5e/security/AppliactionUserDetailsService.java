package mx.edu.utez.aplicacion5e.security;

import mx.edu.utez.aplicacion5e.models.user.BeanUser;
import mx.edu.utez.aplicacion5e.models.user.UserRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AppliactionUserDetailsService implements UserDetailsService {

    private UserRepository userRepository;

    public AppliactionUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        BeanUser userDB = userRepository.findByUsername(username);

        if (userDB == null){
            throw new UsernameNotFoundException(username);
        }


        // maperar correctamente mi usuario de BD a un useario de spring security
        return User.builder()
                .username(userDB.getUsername())
                .password(userDB.getPassword())
                .roles(userDB.getRole().name())
                .disabled(!userDB.isEnabled())
                .build();
    }
}
