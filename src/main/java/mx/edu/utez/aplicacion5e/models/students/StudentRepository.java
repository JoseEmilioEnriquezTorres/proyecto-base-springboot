package mx.edu.utez.aplicacion5e.models.students;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<BeanStudent,Long> {
}
