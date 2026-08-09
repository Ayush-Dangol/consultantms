package com.example.consultantms.repository;

import com.example.consultantms.entity.Consultant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ConsultantRepository extends JpaRepository<Consultant, Long> {

    Page<Consultant> findByNameContainingIgnoreCaseOrTechnologyContainingIgnoreCase(
            String name, String technology, Pageable pageable);

    long countByStatus(String status);

    List<Consultant> findTop5ByOrderByExperienceDesc();
}