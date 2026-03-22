package mx.edu.utez.aplicacion5e.models.students;

import jakarta.persistence.*;
import mx.edu.utez.aplicacion5e.models.course.BeanCourse;
import mx.edu.utez.aplicacion5e.models.user.BeanUser;

import java.util.List;

@Entity
@Table(name = "student")
public class BeanStudent {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   private String fisrtName;
    private String lastName;

    private String code;

    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] photo;

    @Enumerated(EnumType.STRING)
    private ENUM_GENDER gender;

    // relacion 1 a 1 unidireccional con usuario
    @OneToOne
    @JoinColumn(name = "user_id")
    private BeanUser user;

    @ManyToMany
    @JoinTable(
            name = "student_has_courses",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private List<BeanCourse> cursos;
}
