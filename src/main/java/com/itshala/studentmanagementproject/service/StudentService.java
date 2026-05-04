package com.itshala.studentmanagementproject.service;

import com.itshala.studentmanagementproject.dao.StudentDao;
import com.itshala.studentmanagementproject.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    StudentDao studentDao;


    public List<Student> getAllStudents(){
     return    studentDao.getAllStudents();
    }




}
