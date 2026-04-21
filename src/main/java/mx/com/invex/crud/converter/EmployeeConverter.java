package mx.com.invex.crud.converter;

import mx.com.invex.crud.dto.EmployeeDTO;
import mx.com.invex.crud.entity.EmployeeEntity;

import java.util.ArrayList;
import java.util.List;

public class EmployeeConverter {

    /**
     * Convert an entity to a dto
     * @param entity object to DTO
     * @return DTO object
     */
    public static EmployeeDTO toDTO(EmployeeEntity entity){
        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(entity.getId());
        dto.setFirstName(entity.getFirstName());
        dto.setSecondtName(entity.getSecondtName());
        dto.setPaternalSurname(entity.getPaternalSurname());
        dto.setMaternalSurname(entity.getMaternalSurname());
        dto.setAge(entity.getAge());
        dto.setSex(entity.getSex());
        dto.setBirthDate(entity.getBirthDate());
        dto.setPosition(entity.getPosition());
        dto.setStatus(entity.getStatus());
        return dto;
    }

    /**
     * Converts a list of entities to a list of dto
     * @param entities list of objects
     * @return dto list
     */
    public static List<EmployeeDTO> toDTOList(List<EmployeeEntity> entities){
        List<EmployeeDTO> employees = new ArrayList<>();
        for (EmployeeEntity employeeEntity: entities){
            EmployeeDTO employeeDTO = toDTO(employeeEntity);
            employees.add(employeeDTO);
        }
        return employees;
    }

    public static EmployeeEntity toEntity(EmployeeDTO dto){
        EmployeeEntity entity = new EmployeeEntity();
        entity.setId(dto.getId());
        entity.setFirstName(dto.getFirstName());
        entity.setSecondtName(dto.getSecondtName());
        entity.setPaternalSurname(dto.getPaternalSurname());
        entity.setMaternalSurname(dto.getMaternalSurname());
        entity.setAge(dto.getAge());
        entity.setSex(dto.getSex());
        entity.setBirthDate(dto.getBirthDate());
        entity.setPosition(dto.getPosition());
        entity.setStatus(dto.getStatus());
        return entity;
    }
}
