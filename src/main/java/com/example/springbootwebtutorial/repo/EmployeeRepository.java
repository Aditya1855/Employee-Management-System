package com.example.springbootwebtutorial.repo;

import com.example.springbootwebtutorial.entities.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity,Long> {

    List<EmployeeEntity> findByFirstNameIgnoreCaseOrLastNameIgnoreCase(String firstName, String lastName);

}
