package com.university.universityplatform.service;

import com.university.universityplatform.model.FullTimeLecturer;
import com.university.universityplatform.repository.FullTimeLecturerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FullTimeLecturerService {

    private final FullTimeLecturerRepository repository;

    public FullTimeLecturerService(FullTimeLecturerRepository repository) {
        this.repository = repository;
    }

    public List<FullTimeLecturer> findAll() {
        return repository.findAll();
    }

    public void save(FullTimeLecturer lecturer) {
        repository.save(lecturer);
    }
}
