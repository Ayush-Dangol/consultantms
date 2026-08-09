package com.example.consultantms.service;

import com.example.consultantms.entity.Consultant;
import com.example.consultantms.repository.ConsultantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
@Service

public class ConsultantService {
    
    private ConsultantRepository consultantRepository;

    @Autowired
    
    public ConsultantService(ConsultantRepository consultantRepository) {
        this.consultantRepository = consultantRepository;
    }

    public Page<Consultant> search(String keyword, Pageable pageable) {
        if (keyword == null || keyword.isBlank()) {
            return consultantRepository.findAll(pageable);
        }
        return consultantRepository
            .findByNameContainingIgnoreCaseOrTechnologyContainingIgnoreCase(
                keyword, keyword, pageable);
    }

    public Consultant getById(Long id) {
        return consultantRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException(
                "Consultant not found with id: " + id));
    }

    public Consultant save(Consultant consultant) {
        return consultantRepository.save(consultant);
    }

    public void delete(Long id) {
        if (!consultantRepository.existsById(id)) {
            throw new IllegalArgumentException("Consultant not found with id: " + id);
        }
        consultantRepository.deleteById(id);
    }
    public long getTotalCount() {
        return consultantRepository.count();
    }

    public long getActiveCount() {
        return consultantRepository.countByStatus("Active");
    }

    public long getInactiveCount() {
        return consultantRepository.countByStatus("Inactive");
    }

    public List<Consultant> getTopExperienced() {
    return consultantRepository.findTop5ByOrderByExperienceDesc();
}
}