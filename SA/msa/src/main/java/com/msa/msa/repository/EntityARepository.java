package com.msa.msa.repository;

import com.msa.msa.entity.EntityA;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EntityARepository extends JpaRepository<EntityA, Integer> {
}