package com.university.universityplatform.service;

import com.university.universityplatform.model.FullTimeLecturer;
import com.university.universityplatform.model.PartTimeLecturer;
import com.university.universityplatform.repository.FullTimeLecturerRepository;
import com.university.universityplatform.repository.PartTimeLecturerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LecturerService {

    private final FullTimeLecturerRepository fullTimeRepo;
    private final PartTimeLecturerRepository partTimeRepo;

    public LecturerService(FullTimeLecturerRepository fullTimeRepo,
                           PartTimeLecturerRepository partTimeRepo) {
        this.fullTimeRepo = fullTimeRepo;
        this.partTimeRepo = partTimeRepo;
    }

    public List<FullTimeLecturer> getAllFullTimeLecturers() {
        return fullTimeRepo.findAll();
    }

    public List<PartTimeLecturer> getAllPartTimeLecturers() {
        return partTimeRepo.findAll();
    }
}
