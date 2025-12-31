package com.super_admin_erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.super_admin_erp.model.Engineer;

import java.util.Optional;

@Repository
public interface EngineerRepository extends JpaRepository<Engineer, String> {
    
    // Find the engineer with the highest ID to generate the next one
    Optional<Engineer> findTopByOrderByIdDesc();
    
    // ✅ Updated to findByEmailIgnoreCase to handle potential PostgreSQL case sensitivity issues
    Optional<Engineer> findByEmailIgnoreCase(String email); 
    
//    	@Override
//    	default Optional<Engineer> findById(String id) {
//    		// TODO Auto-generated method stub
//    		return Optional.empty();
//    	}
    	
    	@Query("SELECT e.name FROM Engineer e WHERE e.id = :engineerId")
        String findEngineerName(@Param("engineerId") String engineerId);
}