package com.student.manager;

import org.apache.ibatis.session.SqlSession;
import org.example.util.MyBatisUtil;

import java.util.List;

public class StudentDao {
    public List<Student> findAll() throws Exception {
        try (SqlSession session = MyBatisUtil.openSession()) {
            return session.getMapper(StudentMapper.class).findAll();
        }
    }

    public List<Student> searchStudent(String studentNo, String name) throws Exception {
        try (SqlSession session = MyBatisUtil.openSession()) {
            return session.getMapper(StudentMapper.class).search(studentNo, name);
        }
    }

    public int addStudent(Student student) throws Exception {
        try (SqlSession session = MyBatisUtil.openSession()) {
            int count = session.getMapper(StudentMapper.class).insert(student);
            session.commit();
            return count;
        }
    }

    public int updateStudent(Student student) throws Exception {
        try (SqlSession session = MyBatisUtil.openSession()) {
            int count = session.getMapper(StudentMapper.class).update(student);
            session.commit();
            return count;
        }
    }

    public int deleteStudent(int id) throws Exception {
        try (SqlSession session = MyBatisUtil.openSession()) {
            int count = session.getMapper(StudentMapper.class).deleteById(id);
            session.commit();
            return count;
        }
    }
}
