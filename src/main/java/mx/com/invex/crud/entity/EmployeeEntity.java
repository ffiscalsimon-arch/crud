package mx.com.invex.crud.entity;

import jakarta.persistence.*;
import lombok.Data;

/**
 * Employee entity
 */
@Entity
@Table(name = "empleados")
@Data
public class EmployeeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="primer_nombre")
    private String firstName;

    @Column(name="segundo_nombre")
    private String secondtName;

    @Column(name="apellido_paterno")
    private String paternalSurname;

    @Column(name="apellido_materno")
    private String maternalSurname;

    @Column(name="edad")
    private Integer age;

    @Column(name="sexo")
    private String sex;

    @Column(name="fecha_nacimiento")
    private String birthDate;

    @Column(name="puesto")
    private String position;

    @Column(name="estado")
    private Boolean status;
}
