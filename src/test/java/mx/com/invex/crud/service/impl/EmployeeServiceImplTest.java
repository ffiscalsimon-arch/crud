package mx.com.invex.crud.service.impl;

import mx.com.invex.crud.dto.EmployeeDTO;
import mx.com.invex.crud.entity.EmployeeEntity;
import mx.com.invex.crud.exception.BadRequestException;
import mx.com.invex.crud.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    @Test
    void getAllReturnsEmployeesAsDtoList() {
        EmployeeEntity employee = new EmployeeEntity();
        employee.setId(1L);
        employee.setFirstName("Ana");
        employee.setPaternalSurname("Lopez");
        employee.setMaternalSurname("Diaz");
        employee.setAge(30);
        employee.setSex("F");
        employee.setBirthDate("1994-01-01");
        employee.setPosition("Developer");
        employee.setStatus(true);

        when(employeeRepository.findAll()).thenReturn(List.of(employee));

        List<EmployeeDTO> result = employeeService.getAll();

        assertEquals(1, result.size());
        assertEquals(1L, result.getFirst().getId());
        assertEquals("Ana", result.getFirst().getFirstName());
        assertEquals("Developer", result.getFirst().getPosition());
        assertEquals(true, result.getFirst().getStatus());
    }

    @Test
    void updateThrowsBadRequestWhenEmployeeIdIsMissing() {
        EmployeeDTO employee = new EmployeeDTO();
        employee.setFirstName("Ana");

        BadRequestException exception = assertThrows(BadRequestException.class, () -> employeeService.update(employee));

        assertEquals("Id is required", exception.getMessage());
        verifyNoInteractions(employeeRepository);
    }
}
