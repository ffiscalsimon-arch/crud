package mx.com.invex.crud.dto;

import lombok.Data;

import java.util.List;

@Data
public class EmployeeRequest {
    private List<EmployeeDTO> employees;
}
