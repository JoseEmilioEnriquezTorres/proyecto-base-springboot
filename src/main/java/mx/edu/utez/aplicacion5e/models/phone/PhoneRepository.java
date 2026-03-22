package mx.edu.utez.aplicacion5e.models.phone;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PhoneRepository extends JpaRepository<BeanPhone,Long> {
}
