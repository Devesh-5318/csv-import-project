package com.example.csvimport.service;

import com.example.csvimport.entity.Employee;
import com.example.csvimport.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Transactional
    public void importCsv() throws Exception {

        readAndSave("csv/employee1.csv");
        readAndSave("csv/employee2.csv");
    }

    private void readAndSave(String fileName) throws Exception {

        ClassPathResource resource = new ClassPathResource(fileName);
        BufferedReader reader = new BufferedReader(
                        new InputStreamReader(
                                resource.getInputStream()));

        String line;
        reader.readLine();

        List<Employee> employees = new ArrayList<>();

        while ((line = reader.readLine()) != null) {
            Employee employee = convertToEmployee(line);
            employees.add(employee);

            if (employees.size() == 1000) {
                employeeRepository.saveAll(employees);
                employees.clear();
            }
        }
        if (!employees.isEmpty()) {
            employeeRepository.saveAll(employees);
        }
    }

    private Employee convertToEmployee(String line) {

        String[] arr = line.split(",");
        Employee employee = new Employee();

        employee.setId(Long.parseLong(arr[0].trim()));
        employee.setName(arr[1].trim());
        employee.setEmail(arr[2].trim());
        employee.setAddress(arr[3].trim());
        employee.setCity(arr[4].trim());

        return employee;
    }
}