package com.itshala.studentmanagementproject.dao;

import com.itshala.studentmanagementproject.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentDao {

   @Autowired
  JdbcTemplate jdbcTemplate;


   public List<Student> getAllStudents(){
String sql="select*from student";
       List<Student> students = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Student.class));
       return students;

   }




}
