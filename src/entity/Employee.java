package entity;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

public class Employee extends Person {

    // salário
    private BigDecimal salary;

    // função
    private String profession;

    public Employee() {

    }

    public Employee(String name, LocalDate birthDate, BigDecimal salary, String profession) {
        super(name, birthDate);
        this.salary = salary;
        this.profession = profession;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    public String getProfession() {
        return profession;
    }

    public void setProfession(String profession) {
        this.profession = profession;
    }

    public void increaseSalaryByPercent(BigDecimal percentInDecimal) {
        BigDecimal oldSalary = this.salary;
        this.salary = oldSalary.multiply(percentInDecimal.add(BigDecimal.valueOf(1)));
    }

    public BigDecimal howManyMinSalaries() {
        return this.getSalary().divide(BigDecimal.valueOf(1212), 2, RoundingMode.HALF_UP);
    }
}
