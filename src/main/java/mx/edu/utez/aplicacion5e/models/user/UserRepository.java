package mx.edu.utez.aplicacion5e.models.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<BeanUser,Long> {

    BeanUser findByUsername(String username);

    @NativeQuery("SELECT * FROM USER WHERE EMAIL = :email LIMIT 1")
    BeanUser findByEmail(
            @Param("email") String email
    );
}
