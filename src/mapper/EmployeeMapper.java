package mapper;

import dto.EmployeeResponseDTO;
import entity.Employee;
import utils.GlobalConverter;

public class EmployeeMapper {

    public EmployeeResponseDTO toResponseDTOByEntity(Employee employee) {
        String birthDay = GlobalConverter.toBrazilFormDate(employee.getBirthDay());
        String salary = GlobalConverter.formatDecimal(employee.getSalary());
        return new EmployeeResponseDTO(employee.getName(), birthDay, salary, employee.getProfession());
    }
}
