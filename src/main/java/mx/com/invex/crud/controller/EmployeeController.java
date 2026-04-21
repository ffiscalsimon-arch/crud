package mx.com.invex.crud.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import mx.com.invex.crud.dto.EmployeeDTO;
import mx.com.invex.crud.dto.EmployeeRequest;
import mx.com.invex.crud.exception.BadRequestException;
import mx.com.invex.crud.exception.NotFoundException;
import mx.com.invex.crud.service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CRUD controller
 */
@RestController
@RequestMapping("/employees")
@Tag(name = "Employees", description = "CRUD employees" )
public class EmployeeController {

    private final Logger logger = LoggerFactory.getLogger(EmployeeController.class);
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    /**
     * Get all employees
     *
     * @return employees list
     */
    @Operation(summary = "All employees", description = "Devuelve el listado de todos los empleados registrados.")
    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees() {
        List<EmployeeDTO> employees = employeeService.getAll();
        return ResponseEntity.ok(employees);
    }

    /**
     * Get employee by id
     *
     * @param id employee to find
     * @return Employee object
     */
    @Operation(summary = "Employee by id", description = "Recupera el detalle de un empleado por su ID.")
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable String id) {
        try {
            EmployeeDTO employee = employeeService.getById(id);
            return ResponseEntity.ok(employee);
        } catch (NotFoundException e) {
            logger.debug("Not found employee");
            return ResponseEntity.noContent().build();
        } catch (NumberFormatException e) {
            logger.warn("Id not is numeric");
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Stores one or more employees
     *
     * @param employeeRequest employees
     * @return Status action
     */
    @Operation(summary = "Save employee", description = "Permite insertar uno o varios empleados en una misma petición.")
    @PostMapping
    public ResponseEntity<EmployeeRequest> saveEmployees(@RequestBody @Valid EmployeeRequest employeeRequest) {
        try {
            employeeService.save(employeeRequest);
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch (BadRequestException e) {
            logger.warn(e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }


    /**
     * Update employee
     * @param id employee id
     * @param employeeDTO employee object
     * @return status action
     */
    @Operation(summary = "Update employee", description = "Actualiza todos o algunos de los campos de un empleado. ")
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDTO> updateEmployee(@PathVariable String id, @RequestBody @Valid EmployeeDTO employeeDTO) {
        try {
            Long employeeId = Long.parseLong(id);
            employeeDTO.setId(employeeId);
            EmployeeDTO employee = employeeService.update(employeeDTO);
            return ResponseEntity.ok(employee);
        } catch (NumberFormatException | BadRequestException e) {
            logger.warn(e.getMessage());
            return ResponseEntity.badRequest().build();
        } catch (NotFoundException e) {
            logger.warn(e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Delete employee
     * @param id employee id
     * @return status action
     */
    @Operation(summary = "Delete employee", description = "Elimina un empleado por su ID.")
    @DeleteMapping("/{id}")
    public ResponseEntity deleteEmployee(@PathVariable String id){
        try {
            employeeService.delete(id);
            return ResponseEntity.ok().build();
        }catch (NumberFormatException e){
            logger.warn(e.getMessage());
            return ResponseEntity.badRequest().build();
        } catch (NotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * search for employees by text string
     * @param name employee name
     * @return List of employees
     */
    @Operation(summary = "Search employee", description = "Buscar empleados por nombre (búsqueda parcial).")
    @GetMapping("/search")
    public ResponseEntity<List<EmployeeDTO>> searchEmployee(@RequestParam(name = "name") String name) {
        try {
            List<EmployeeDTO> employees = employeeService.search(name);
            return ResponseEntity.ok(employees);
        } catch (NotFoundException e) {
            logger.debug(e.getMessage());
            return ResponseEntity.noContent().build();
        }
    }
}
