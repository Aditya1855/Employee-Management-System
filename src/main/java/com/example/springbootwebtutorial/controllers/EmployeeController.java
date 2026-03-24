package com.example.springbootwebtutorial.controllers;

import com.example.springbootwebtutorial.dto.EmployeeDto;
import com.example.springbootwebtutorial.entities.EmployeeEntity;
import com.example.springbootwebtutorial.repo.EmployeeRepository;
import com.example.springbootwebtutorial.services.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public EmployeeDto addEmployee(@RequestBody EmployeeDto employeeDto){
        return employeeService.addEmployee(employeeDto);
    }

    @GetMapping("/{employeeid}")
    public EmployeeDto getEmployeeById(@PathVariable Long employeeid){
        return employeeService.getById(employeeid);
    }

    @GetMapping("/name")
    public List<EmployeeDto> findByName(@RequestParam String name){
        return employeeService.getByName(name);
    }

    @GetMapping("/all")
    public List<EmployeeDto> findAll(){
        return employeeService.findAll();
    }

    @PutMapping("/{id}")
    public EmployeeDto updateById(@RequestBody EmployeeDto employeeDto,@PathVariable Long id){
        return employeeService.updateById(employeeDto,id);
    }

    @DeleteMapping("/{id}")
    public boolean deleteById(@PathVariable Long id){
        return employeeService.deleteById(id);
    }

    @PatchMapping("/{id}")
    public EmployeeDto updateEmployeeById(Map<String, Object> updates, Long id){
        return employeeService.updateEmployeeById(updates,id);
    }
}
