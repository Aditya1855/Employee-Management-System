package com.example.springbootwebtutorial.services;

import com.example.springbootwebtutorial.dto.EmployeeDto;
import com.example.springbootwebtutorial.entities.EmployeeEntity;
import com.example.springbootwebtutorial.repo.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.security.Key;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    public List<EmployeeDto> getByName(String name){
        List<EmployeeEntity> employeeEntity=employeeRepository.findByFirstNameIgnoreCaseOrLastNameIgnoreCase(name,name);
        return employeeEntity.stream().map(EmployeeEntity->modelMapper.map(EmployeeEntity,EmployeeDto.class)).collect(Collectors.toList());
    }

    public EmployeeDto addEmployee(EmployeeDto employeeDto){
        EmployeeEntity toSaveEntity = modelMapper.map(employeeDto, EmployeeEntity.class);
        EmployeeEntity employeeEntity =employeeRepository.save(toSaveEntity);
        return modelMapper.map(employeeEntity, EmployeeDto.class);

    }
    public List<EmployeeDto> findAll(){
        List<EmployeeEntity> employeeEntities = employeeRepository.findAll();
        return employeeEntities.stream().map(EmployeeEntity->modelMapper.map(EmployeeEntity, EmployeeDto.class)).collect(Collectors.toList());
    }

    public EmployeeDto getById(Long id){
        EmployeeEntity employeeEntity = employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("Employee not Found"));
        return modelMapper.map(employeeEntity, EmployeeDto.class);
    }

    public EmployeeDto updateById(EmployeeDto employeeDto, Long id) {
        EmployeeEntity emp = modelMapper.map(employeeDto,EmployeeEntity.class);
        emp.setId(id);
        EmployeeEntity savedEmployee = employeeRepository.save(emp);
        return modelMapper.map(savedEmployee,EmployeeDto.class);
    }

    public boolean ExistsById(Long id){
        return employeeRepository.existsById(id);
    }

    public boolean deleteById(Long id) {
        boolean exists = ExistsById(id);
        if(!exists) return false;
        employeeRepository.deleteById(id);
        return true;
    }

    public EmployeeDto updateEmployeeById(Map<String, Object> updates, Long id) {
        boolean exists = ExistsById(id);
        if(!exists) return null;
        EmployeeEntity emp = employeeRepository.findById(id).orElse(null);
        updates.forEach((field,value)->{
            Field fieldToBeUpdated = ReflectionUtils.findField(EmployeeEntity.class, field);
            fieldToBeUpdated.setAccessible(true);
            ReflectionUtils.setField(fieldToBeUpdated, emp, value);
        });
        return modelMapper.map(employeeRepository.save(emp), EmployeeDto.class);
    }
}
