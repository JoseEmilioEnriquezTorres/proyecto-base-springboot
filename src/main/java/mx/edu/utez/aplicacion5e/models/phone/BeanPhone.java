package mx.edu.utez.aplicacion5e.models.phone;

import jakarta.persistence.*;
import mx.edu.utez.aplicacion5e.models.students.BeanStudent;

@Entity
@Table(name = "phone")
public class BeanPhone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String number;

    // relacion muchos a uno unidireccional
    @ManyToOne
    @JoinColumn(name = "student_id")
    private BeanStudent student;
}
