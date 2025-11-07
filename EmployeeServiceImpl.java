package com.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class EmployeeServiceImpl implements EmployeeService {

    List<Employee> employees = new ArrayList<>();



        public EmployeeServiceImpl() {
            employees.add(new Employee(101, "Alice", "IT", 60000));
            employees.add(new Employee(102, "Bob", "HR", 45000));
            employees.add(new Employee(103, "Charlie", "IT", 75000));
            employees.add(new Employee(104, "David", "Finance", 50000));
            employees.add(new Employee(105, "Eva", "IT", 80000));
        }
        @Override
        public void addEmployee (Employee e){
            employees.add(e);
        }

        @Override
        public List<Employee> getAllEmployees(){
            return employees;
        }

        @Override
        public List<Employee> sortByName(){
            return employees.stream().sorted(Comparator.comparing(Employee::getName)).collect(Collectors.toList());
        }

        @Override
        public List<Employee> sortBySalaryDesc(){
            return employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).collect(Collectors.toList());
        }

        @Override
        public Employee searchById(int id) throws EmployeeNotFoundException {
            return employees.stream()
                    .filter(e->e.getId()==id)
                    .findFirst().orElseThrow(()->new EmployeeNotFoundException("employee with id"+id+"not found"));
        }

        @Override
        public List<Employee> filterByDepartment(String department) throws EmployeeNotFoundException {
            List<Employee> FilteredEmployees = employees.stream()
                    .filter(e->e.getDepartment().equalsIgnoreCase(department)).collect(Collectors.toList());
            if(FilteredEmployees.isEmpty()){
                throw new EmployeeNotFoundException("no employee found in department"+department);
            }
            return FilteredEmployees;
        }
        @Override
        public double calculateAverageSalary(){
            return employees.stream().mapToDouble(Employee::getSalary).average().orElse(0.0);

        }
        @Override
        public Employee getHighestPaidEmployee(){
            return employees.stream().max(Comparator.comparing(Employee::getSalary)).orElse(null);
        }
        @Override
        public Employee getLowestPaidEmployee(){
            return employees.stream().min(Comparator.comparing(Employee::getSalary)).orElse(null);
        }

        @Override
        public Map<String, List<Employee>> getGroupByDepartment(){
            return employees.stream().collect(Collectors.groupingBy(Employee::getDepartment));
        }
        @Override
        public Map<String, List<Employee>> groupByDepartment(){
            return employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.toList()));
        }



    }



