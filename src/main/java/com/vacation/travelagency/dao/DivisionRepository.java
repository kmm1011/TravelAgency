package com.vacation.travelagency.dao;

import com.vacation.travelagency.entities.Division;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin("http://localhost:4200")
public interface DivisionRepository  extends JpaRepository<Division, Long> {
}

