package mx.edu.utez.aplicacion5e.controllers.student;

import lombok.Getter;
import mx.edu.utez.aplicacion5e.services.student.StudentService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
@CrossOrigin({"*"})
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public String HolaMundo(){
        return "Hola mundo";
    }
}
