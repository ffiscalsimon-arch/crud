package mx.com.invex.crud.service.impl;

import mx.com.invex.crud.converter.EmployeeConverter;
import mx.com.invex.crud.dto.EmployeeDTO;
import mx.com.invex.crud.dto.EmployeeRequest;
import mx.com.invex.crud.entity.EmployeeEntity;
import mx.com.invex.crud.exception.BadRequestException;
import mx.com.invex.crud.exception.NotFoundException;
import mx.com.invex.crud.repository.EmployeeRepository;
import mx.com.invex.crud.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    /**
     * Returns the list of all employees
     *
     * @return List<EmployeeDTO>
     */
    @Override
    public List<EmployeeDTO> getAll() {
        List<EmployeeEntity> employees = employeeRepository.findAll();
        return EmployeeConverter.toDTOList(employees);
    }

    /**
     * Returns the employee by ID
     *
     * @param id employee identifier
     * @return EmployeeDTO
     */
    @Override
    public EmployeeDTO getById(String id) throws NotFoundException {
        Long employeeId = Long.parseLong(id);
        Optional<EmployeeEntity> employeeEntity = employeeRepository.findById(employeeId);
        if (employeeEntity.isEmpty()) {
            throw new NotFoundException("Employee not found");
        }
        return EmployeeConverter.toDTO(employeeEntity.get());

    }

    /**
     * Store one or more employees
     *
     * @param employeeRequest list of employees to store
     */
    @Override
    public void save(EmployeeRequest employeeRequest) throws BadRequestException {
        if (employeeRequest.getEmployees() == null || employeeRequest.getEmployees().isEmpty()) {
            throw new BadRequestException("No data to store");
        }
        for (EmployeeDTO employeeDTO : employeeRequest.getEmployees()) {
            EmployeeEntity employeeEntity = EmployeeConverter.toEntity(employeeDTO);
            employeeRepository.save(employeeEntity);
        }
    }

    /**
     * Update an employee
     *
     * @param employee object to update
     * @return EmployeeDTO
     */
    @Override
    public EmployeeDTO update(EmployeeDTO employee) throws BadRequestException, NotFoundException {
        if (employee == null || employee.getId() == null) {
            throw new BadRequestException("Id is required");
        }

        Optional<EmployeeEntity> employeeEntity = employeeRepository.findById(employee.getId());
        if (employeeEntity.isEmpty()) {
            throw new NotFoundException("Not found");
        }
        EmployeeEntity entity = EmployeeConverter.toEntity(employee);
        employeeRepository.saveAndFlush(entity);
        return employee;
    }

    /**
     * Delete an employee by ID
     *
     * @param id employee identifier to be deleted
     */
    @Override
    public void delete(String id) throws NotFoundException {
        Long employeeId = Long.parseLong(id);
        Optional<EmployeeEntity> employeeEntity = employeeRepository.findById(employeeId);
        if (employeeEntity.isEmpty()) {
            throw new NotFoundException("Not found");
        }
        employeeRepository.delete(employeeEntity.get());
    }

    /**
     * Search for an employee by name, using the input string
     *
     * @param text text to search
     * @return List of employees matching the entry string
     */
    @Override
    public List<EmployeeDTO> search(String text) throws NotFoundException {
        if (text == null || text.trim().isEmpty()) {
            throw new NotFoundException("Text is required");
        }
        List<EmployeeEntity> employeeEntities = employeeRepository.findAll();
        List<EmployeeEntity> employeesFiltered = employeeEntities.stream()
                .filter(e -> e.getFirstName().toLowerCase().contains(text.trim().toLowerCase()))
                .toList();
        return EmployeeConverter.toDTOList(employeesFiltered);
    }
}
