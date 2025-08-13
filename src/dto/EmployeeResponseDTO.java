package dto;

import java.math.BigDecimal;

public record EmployeeResponseDTO(
        String name,
        String birthDay,
        String salary,
        String profession
) {
}
