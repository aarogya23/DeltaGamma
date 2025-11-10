package com.DeltaGamma.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.DeltaGamma.Model.McqClass;

public interface McqRepository extends JpaRepository<McqClass, Integer> {


	List<McqClass> findBySubject(String subject);
	
	@Query("SELECT DISTINCT m.subject FROM McqClass m WHERE m.subject IS NOT NULL")
    List<String> findDistinctSubjects();
	
}
