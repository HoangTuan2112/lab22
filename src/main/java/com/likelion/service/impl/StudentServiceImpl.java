package com.likelion.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.likelion.dto.StudentDTO;
import com.likelion.entity.Student;
import com.likelion.exception.ResourceNotFoundException;
import com.likelion.mapper.CustomStudentMapper;
import com.likelion.repository.StudentRepository;
import com.likelion.service.StudentService;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final CustomStudentMapper customStudentMapper;

    public StudentServiceImpl(StudentRepository studentRepository, CustomStudentMapper customStudentMapper) {
        this.studentRepository = studentRepository;
        this.customStudentMapper = customStudentMapper;
    }

    @Override
    public StudentDTO findById(Long id) {
      return studentRepository.findById(id).map(customStudentMapper::toDTO).orElseThrow(() -> new ResourceNotFoundException("Student not found"));
    }

    @Override
    public List<StudentDTO> findAll() {
      return studentRepository.findAll().stream().map(customStudentMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public StudentDTO save(StudentDTO studentDTO) {
       Student student = customStudentMapper.toEntity(studentDTO);
       Student savedStudent = studentRepository.save(student);
       return customStudentMapper.toDTO(savedStudent);
    }

    @Override
    public StudentDTO update(Long id, StudentDTO studentDTO) {
        Student student = customStudentMapper.toEntity(studentDTO);
        student.setId(id);
        if(!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Student not found");
        }
        Student updatedStudent = studentRepository.save(student);
        return customStudentMapper.toDTO(updatedStudent);
    }

    @Override
    public void delete(Long id) {
        if(!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Student not found");
        }
        studentRepository.deleteById(id);
    }

   
}
