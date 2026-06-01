package com.project.newproject.repository;

import com.project.newproject.entity.employeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface employeeRepository extends JpaRepository<employeeEntity, Long> {

    List<employeeEntity> findByJoiningDate(LocalDate joiningDate);
}
