package com.javalearning.employeemanagementsystem.shared.data.repository.jpa;

import com.javalearning.employeemanagementsystem.shared.data.model.Division;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DivisionJpaRepository extends JpaRepository<Division, Long> {
}
