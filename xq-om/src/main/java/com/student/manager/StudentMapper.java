package com.student.manager;

import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface StudentMapper {
    List<Student> findAll();

    List<Student> search(@Param("studentNo") String studentNo, @Param("name") String name);

    Student findById(Integer id);

    int insert(Student student);

    int update(Student student);

    int deleteById(Integer id);
}
