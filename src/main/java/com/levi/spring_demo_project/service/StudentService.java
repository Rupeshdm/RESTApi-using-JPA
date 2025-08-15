package com.levi.spring_demo_project.service;

import com.levi.spring_demo_project.model.Student;
import com.levi.spring_demo_project.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getStudentDetails(){
        return studentRepository.findAll();
    }

    public Student getStudentById(int id){
        return studentRepository.findById(id).orElse(new Student());
    }

    public Student addStudent(Student student)
    {
        return studentRepository.save(student);
    }

    public Student addStudentById(int id,Student student)
    {
        return studentRepository.save(student);
    }

    public boolean removeStudentById(int id)
    {
        if(studentRepository.existsById(id))
        {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }

        public List<Student> getByPagination(int offset,int pagesize)
    {
       // Pageable page=PageRequest.of(offset,pagesize);
        return studentRepository.findAll(PageRequest.of(offset, pagesize)).getContent();
    }

    public List<Student> getByPaginationAndSort(int page, int pageSize, String field) {
        return studentRepository
                .findAll(PageRequest.of(page, pageSize, Sort.by(Sort.Direction.ASC, field)))
                .getContent();
    }    


    public List<Student> sortByField(String field)
    {
     return studentRepository.findAll(Sort.by(Sort.Direction.ASC,field));
    } 


}
