package com.university.universityplatform.service;

import com.university.universityplatform.model.PartTimeLecturer;
import com.university.universityplatform.repository.PartTimeLecturerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PartTimeLecturerService {

    private final PartTimeLecturerRepository repository;

    public PartTimeLecturerService(PartTimeLecturerRepository repository) {
        this.repository = repository;
    }

    public List<PartTimeLecturer> findAll() {
        return repository.findAll();
    }

    public void save(PartTimeLecturer lecturer) {
        repository.save(lecturer);
    }
}
