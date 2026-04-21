package mx.com.invex.crud.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * Empoyee DTO
 */
@Data
public class EmployeeDTO {

    private Long id;

    @NotNull
    private String firstName;

    private String secondtName;

    @NotNull
    private String paternalSurname;

    @NotNull
    private String maternalSurname;

    @NotNull
    private Integer age;

    @NotNull
    private String sex;

    @NotNull
    private String birthDate;

    @NotNull
    private String position;

    @NotNull
    private Boolean status;
}
