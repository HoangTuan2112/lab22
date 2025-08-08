package com.likelion.service;

import java.util.List;
import java.util.Optional;

import com.likelion.dto.StudentDTO;

public interface StudentService {

    StudentDTO findById(Long id);
    List<StudentDTO> findAll();
    StudentDTO save(StudentDTO studentDTO);
    StudentDTO update(Long id, StudentDTO studentDTO);
    void delete(Long id);
    
}
