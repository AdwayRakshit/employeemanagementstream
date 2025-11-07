package com.example;

import java.util.List;
import java.util.Map;

public interface EmployeeService {
  void addEmployee(Employee e);
  List<Employee> getAllEmployees();
  List<Employee> sortByName();
  List<Employee> sortBySalaryDesc();
  Employee searchById(int id)throws EmployeeNotFoundException;
  List<Employee> filterByDepartment(String department)throws EmployeeNotFoundException;
  double calculateAverageSalary();
  Employee getHighestPaidEmployee();
  Employee getLowestPaidEmployee();
  Map<String, List<Employee>> getGroupByDepartment();




    Map<String, List<Employee>> groupByDepartment();


}
