package com.cts.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cts.entity.ShiftType;

public interface ShiftTypeRepository extends JpaRepository<ShiftType, Long> {
	
	Optional<ShiftType> findByShiftName(String shiftName);
}
