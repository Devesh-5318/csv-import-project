package com.example.csvimport.controller;

import com.example.csvimport.service.EmployeeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping("/import")
    public String importData() throws Exception {
        service.importCsv();
        return "CSV Imported Successfully";
    }
}