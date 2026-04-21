package mx.com.invex.crud.service;

import mx.com.invex.crud.dto.EmployeeDTO;
import mx.com.invex.crud.dto.EmployeeRequest;
import mx.com.invex.crud.exception.BadRequestException;
import mx.com.invex.crud.exception.NotFoundException;

import java.util.List;

public interface EmployeeService {

    /**
     * Returns the list of all employees
     * @return List<EmployeeDTO>
     */
    List<EmployeeDTO> getAll();

    /**
     * Returns the employee by ID
     * @param id employee identifier
     * @return EmployeeDTO
     */
    EmployeeDTO getById(String id) throws NotFoundException;

    /**
     * Store one or more employees
     * @param employeeRequest list of employees to store
     * @return EmployeeDTO
     */
    void save(EmployeeRequest employeeRequest) throws BadRequestException;

    /**
     * Update an employee
     * @param employee object to update
     * @return EmployeeDTO
     */
    EmployeeDTO update(EmployeeDTO employee) throws BadRequestException, NotFoundException;

    /**
     * Delete an employee by ID
     * @param id employee identifier to be deleted
     */
    void delete(String id) throws NotFoundException;

    /**
     * Search for an employee by name, using the input string
     * @param text text to search
     * @return List of employees matching the entry string
     */
    List<EmployeeDTO> search(String text) throws NotFoundException;
}
