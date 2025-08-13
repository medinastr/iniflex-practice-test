package service;

import dto.EmployeeResponseDTO;
import exception.ObjectNotFoundException;
import mapper.EmployeeMapper;
import entity.Employee;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class EmployeeService {

    EmployeeMapper employeeMapper = new EmployeeMapper();

    private final List<Employee> employeeList = new ArrayList<>(List.of(
            new Employee("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"),
            new Employee("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"),
            new Employee("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"),
            new Employee("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("1911.968"), "Diretor"),
            new Employee("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"),
            new Employee("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"),
            new Employee("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"),
            new Employee("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"),
            new Employee("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.65"), "Eletricista"),
            new Employee("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente")
    ));

    // PERSISTENCE

    public void updateAllSalariesByPercent(double percent) {
        BigDecimal percentInDecimal = BigDecimal.valueOf(percent);
        for (Employee employee : employeeList) {
            employee.increaseSalaryByPercent(percentInDecimal);
        }
    }

    public void delete(Employee employee) {
        employeeList.remove(employee);
    }

    // READ

    public List<Employee> getEmployeesList() {
        return employeeList;
    }

    public void showAll(List<Employee> employees) {
        System.out.println("----------EMPLOYEES---------------------------------------------------------------");
        List<EmployeeResponseDTO> response = employees.stream()
                .map(employee -> employeeMapper.toResponseDTOByEntity(employee))
                .toList();
        response.forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");
    }

    public LinkedHashMap<String, List<Employee>> getMapByProfession() {
        LinkedHashMap<String, List<Employee>> map = new LinkedHashMap<>();
        employeeList.forEach(employee -> {
            if(!map.containsKey(employee.getProfession())) {
                List<Employee> employees = employeeList.stream()
                        .filter(e -> Objects.equals(employee.getProfession(), e.getProfession()))
                        .toList();
                map.put(employee.getProfession(), employees);
            }
        });
        return map;
    }

    public List<Employee> getSortEmployeesByName() {
        return employeeList.stream()
                .sorted(Comparator.comparing(Employee::getName))
                .toList();
    }

    public Map<String, BigDecimal> getMinSalariesMap() {
        return employeeList.stream()
                .collect(Collectors.toMap(Employee::getName, Employee::howManyMinSalaries));
    }

    public BigDecimal countAllSalaries() {
        return employeeList.stream()
                .map(Employee::getSalary)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public List<Employee> findByMonthOfBirthDayInterval(Integer startMonth, Integer endMonth) {
        return employeeList.stream()
                .filter(employee -> {
                    int month = employee.getBirthDay().getMonthValue();
                    return month >= startMonth && month <= endMonth;
                })
                .toList();
    }

    public Employee findByName(String name) {
        return employeeList.stream()
                .filter(employee -> Objects.equals(name, employee.getName()))
                .findFirst()
                .orElseThrow(() -> new ObjectNotFoundException("Employee not found."));
    }

    public Employee findOldest() {
        return employeeList.stream()
                .min(Comparator.comparing(Employee::getBirthDay))
                .orElse(null);
    }

    // VALIDATION


}
