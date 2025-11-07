package com.example;

import java.util.List;
import java.util.Map;

//define operations
public interface EmployeeSevice {
    void addEmployee(Employee employee);
    List<Employee> getEmployees();
    List<Employee> sortEmployees();
    List<Employee> sortEmployeesBySalaryDesc();
    Employee searchEmployee(int id)throws EmployeeNotFoundException;
    List<Employee> filterByDepartment(String dept)throws EmployeeNotFoundException;
    double calculateAverageSalary();
    Employee getHighestpaidEmployee();
    Employee getLowestpaidEmployee();
    Map<String, List<Employee>> groupByDepartment();


}

