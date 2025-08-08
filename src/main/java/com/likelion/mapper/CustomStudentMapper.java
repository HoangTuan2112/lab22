package com.likelion.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.likelion.dto.StudentDTO;
import com.likelion.entity.Student;

@Mapper(componentModel = "spring")
public interface CustomStudentMapper {
    StudentDTO toDTO(Student student);
    Student toEntity(StudentDTO studentDTO);
    List<StudentDTO> toDTOList(List<Student> students);
    List<Student> toEntityList(List<StudentDTO> studentDTOs);
}
