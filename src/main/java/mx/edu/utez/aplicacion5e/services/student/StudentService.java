package mx.edu.utez.aplicacion5e.services.student;

import mx.edu.utez.aplicacion5e.models.students.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }
}
