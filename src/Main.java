import entity.Employee;
import service.EmployeeService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        EmployeeService employeeService = new EmployeeService();

        // 3.1
        System.out.println("\n\n3.1 - Inserir todos os funcionários, na mesma ordem e informações da tabela acima.");
        System.out.println("--------------------------------------------------------------------------------------------");
        List<Employee> employeeList = employeeService.getEmployeesList();
        employeeService.showAll(employeeList);

        // 3.2
        System.out.println("\n\n3.2 – Remover o funcionário “João” da lista.");
        System.out.println("--------------------------------------------------------------------------------------------");
        Employee employee = employeeService.findByName("João");
        employeeService.delete(employee);
        System.out.println("Funcionário removido com sucesso.");

        // 3.3
        System.out.println("\n\n3.3 – Imprimir todos os funcionários com todas suas informações, sendo que: (...)");
        System.out.println("--------------------------------------------------------------------------------------------");
        List<Employee> employees = employeeService.getEmployeesList();
        employeeService.showAll(employees);

        // 3.4
        System.out.println("\n\n3.4 – Os funcionários receberam 10% de aumento de salário, atualizar a lista de funcionários com novo valor.");
        System.out.println("--------------------------------------------------------------------------------------------");
        employeeService.updateAllSalariesByPercent(0.10);
        System.out.println("Salários aumentados em 10% com sucesso.");

        // 3.5
        System.out.println("\n\n3.5 – Agrupar os funcionários por função em um MAP, sendo a chave a “função” e o valor a “lista de funcionários”.");
        System.out.println("--------------------------------------------------------------------------------------------");
        LinkedHashMap<String, List<Employee>> professionsMap = employeeService.getMapByProfession();
        System.out.println("Map de funcionários por profissão criado.");

        // 3.6
        System.out.println("\n\n3.6 – Imprimir os funcionários, agrupados por função.");
        System.out.println("--------------------------------------------------------------------------------------------");
        professionsMap.forEach((k, v) -> {
            System.out.println(k + " - Funcionários: ");
            v.forEach(e -> System.out.println("\tNome: " + e.getName()));
        });

        // 3.8
        System.out.println("\n\n3.8 – Imprimir os funcionários que fazem aniversário no mês 10 e 12.");
        System.out.println("--------------------------------------------------------------------------------------------");
        List<Employee> employeesByMonth = employeeService.findByMonthOfBirthDayInterval(10, 12);
        employeeService.showAll(employeesByMonth);

        // 3.9 Funcionário mais idade
        System.out.println("\n\n3.9 – Imprimir o funcionário com a maior idade, exibir os atributos: nome e idade.");
        System.out.println("--------------------------------------------------------------------------------------------");
        Employee oldestEmployee = employeeService.findOldest();
        int age = LocalDate.now().getYear() - oldestEmployee.getBirthDay().getYear();
        System.out.println("Nome: " + oldestEmployee.getName() + " - Age: " + age);

        // 3.10
        System.out.println("\n\n3.10 – Imprimir a lista de funcionários por ordem alfabética.");
        System.out.println("--------------------------------------------------------------------------------------------");
        List<Employee> sortEmployees = employeeService.getSortEmployeesByName();
        employeeService.showAll(sortEmployees);

        // 3.11
        System.out.println("\n\n3.11 – Imprimir o total dos salários dos funcionários.");
        System.out.println("--------------------------------------------------------------------------------------------");
        BigDecimal salariesSum = employeeService.countAllSalaries();
        System.out.println("Total dos salários: " + salariesSum);

        // 3.12
        System.out.println("\n\n3.12 – Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$1212.00.");
        System.out.println("--------------------------------------------------------------------------------------------");
        Map<String, BigDecimal> minSalariesMap = employeeService.getMinSalariesMap();
        minSalariesMap.forEach((k,v) -> System.out.println("Name: " + k + " - Salaries: " + v));
    }
}