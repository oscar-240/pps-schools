package com.pps.schools.repository;

import com.pps.schools.entity.School;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SchoolRepository extends JpaRepository<School, Long>  {

    List<School> findByStatus(String status);
}
